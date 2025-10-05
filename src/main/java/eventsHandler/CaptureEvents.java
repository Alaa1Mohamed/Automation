package eventsHandler;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.logging.LogEntry;
import pages.BasePage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CaptureEvents extends BasePage {

    private static final String SECLIB_1 = "SecLib.SecLib1:";
    private static final String SECLIB_2 = "SecLib.SecLib2:";
    private static final String SECLIB_3 = "SecLib.SecLib3:";
    private static final int POLLING_INTERVAL_MS = 500;
    private static final int NETWORK_EVENT_WAIT_MS = 5000;
    private static final int DEFAULT_EVENT_WAIT_MS = 3000;
    private static final int INITIAL_WAIT_MS = 2000;

    private final Gson gson;

    public CaptureEvents(AppiumDriver driver) {
        super(driver);
        this.gson = new Gson();
    }

    // Get SecLib marker based on instance name
    private String getSecMarker(String instance) {
        switch (instance.toLowerCase()) {
            case "instanceone":
                return SECLIB_1;
            case "instancetwo":
                return SECLIB_2;
            case "instancethree":
                return SECLIB_3;
            default:
                return SECLIB_3;
        }
    }

    // Main method to capture iOS events from syslog
    private List<Map<String, Object>> captureIOSEvents(String instance) {
        String secMarker = getSecMarker(instance);
        List<Map<String, Object>> events = new ArrayList<>();

        try {
            List<LogEntry> logEntries = driver.manage().logs().get("syslog").getAll();

            System.out.println("\n========== Capturing Events ==========");
            System.out.println("Looking for marker: " + secMarker);
            System.out.println("Total log entries: " + logEntries.size());

            for (int i = 0; i < logEntries.size(); i++) {
                String msg = logEntries.get(i).getMessage();

                if (msg.contains(secMarker)) {
                    // Check if next line is "{"
                    if (i + 1 < logEntries.size() && logEntries.get(i + 1).getMessage().trim().equals("{")) {
                        System.out.println("\n✓ Found marker at index " + i + " (next line is '{')");

                        StringBuilder eventBuilder = new StringBuilder("{");
                        i += 2; // Skip marker line and "{" line

                        // Collect JSON lines
                        while (i < logEntries.size()) {
                            String logMsg = logEntries.get(i).getMessage();
                            eventBuilder.append(logMsg);

                            if (logMsg.trim().equals("}")) {
                                break;
                            }
                            i++;
                        }

                        String event = eventBuilder.toString();

                        // Clean up
                        if (event.contains("134")) {
                            event = event.replaceAll("134", "");
                        }

                        Map<String, Object> parsedEvent = parseEvent(event);

                        if (parsedEvent != null) {
                            events.add(parsedEvent);
                            System.out.println("✓ Event parsed successfully!");
                            System.out.println("  Type: " + parsedEvent.get("event-type"));
                            System.out.println("  Description: " + parsedEvent.get("event-description"));
                        }
                    }
                }
            }

            System.out.println("\n✓ Total events captured: " + events.size());
            System.out.println("======================================\n");

        } catch (Exception e) {
            System.err.println("Failed to capture iOS events: " + e.getMessage());
            e.printStackTrace();
        }

        return events;
    }

    // Parse JSON string to Map
    private Map<String, Object> parseEvent(String eventJson) {
        try {
            String cleanJson = eventJson
                    .trim()
                    .replaceAll("\\s+", " ")
                    .replaceAll("\\n", "")
                    .replaceAll("\\r", "");

            return gson.fromJson(cleanJson, new TypeToken<Map<String, Object>>() {}.getType());

        } catch (JsonSyntaxException e) {
            System.err.println("\n✗ JSON Parse Error:");
            System.err.println("Error: " + e.getMessage());
            System.err.println("First 200 chars: " + eventJson.substring(0, Math.min(200, eventJson.length())));
            return null;
        }
    }

    // Wait for matching events with polling
    private List<Map<String, Object>> waitForMatchingEvents(String instance,
                                                            Map<String, String> expectedKeyValues,
                                                            int timeoutMillis) {
        long startTime = System.currentTimeMillis();
        List<Map<String, Object>> matchingEvents;
        int attemptCount = 0;

        // Initial wait to let events be logged
        try {
            System.out.println("Waiting " + INITIAL_WAIT_MS + "ms for events to be logged...");
            Thread.sleep(INITIAL_WAIT_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        do {
            attemptCount++;
            System.out.println("\nAttempt #" + attemptCount + " to find matching events...");

            List<Map<String, Object>> capturedEvents = captureIOSEvents(instance);
            matchingEvents = filterMatchingEvents(capturedEvents, expectedKeyValues);

            if (!matchingEvents.isEmpty()) {
                System.out.println("✓ Found " + matchingEvents.size() + " matching event(s)");
                return matchingEvents;
            }

            System.out.println("No match found, waiting " + POLLING_INTERVAL_MS + "ms before retry...");

            try {
                Thread.sleep(POLLING_INTERVAL_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Interrupted while waiting for events");
                break;
            }

        } while (System.currentTimeMillis() - startTime < timeoutMillis);

        System.out.println("✗ Timeout reached after " + attemptCount + " attempts");
        return new ArrayList<>();
    }

    // Filter events that match all expected key-value pairs
    private List<Map<String, Object>> filterMatchingEvents(List<Map<String, Object>> events,
                                                           Map<String, String> expectedKeyValues) {
        System.out.println("\nFiltering events...");
        System.out.println("Looking for: " + expectedKeyValues);
        System.out.println("Available events: " + events.size());

        List<Map<String, Object>> matches = events.stream()
                .filter(event -> matchesAllKeyValues(event, expectedKeyValues))
                .collect(Collectors.toList());

        if (matches.isEmpty() && !events.isEmpty()) {
            System.out.println("\nNo matches found. Available event types:");
            events.stream().limit(5).forEach(e -> {
                System.out.println("  - Type: " + e.get("event-type") +
                        ", Description: " + e.get("event-description"));
            });
        }

        return matches;
    }

    // Check if event matches all expected key-value pairs
    private boolean matchesAllKeyValues(Map<String, Object> event, Map<String, String> expectedKeyValues) {
        return expectedKeyValues.entrySet().stream()
                .allMatch(entry -> {
                    Object actualValue = event.get(entry.getKey());
                    return actualValue != null && actualValue.toString().equals(entry.getValue());
                });
    }

    // Determine wait time based on event type
    private int determineWaitTime(Map<String, String> expectedKeyValues) {
        boolean isNetworkEvent = expectedKeyValues.entrySet().stream()
                .anyMatch(entry ->
                        entry.getKey().toLowerCase().contains("network") ||
                                entry.getValue().toLowerCase().contains("network")
                );

        return isNetworkEvent ? NETWORK_EVENT_WAIT_MS : DEFAULT_EVENT_WAIT_MS;
    }

    // Extract single matching event
    public Map<String, Object> extractSingleEvent(Map<String, String> expectedKeyValues, String instance) {
        System.out.println("\n========== Extracting Single Event ==========");
        System.out.println("Instance: " + instance);
        System.out.println("Expected: " + expectedKeyValues);

        int waitTime = determineWaitTime(expectedKeyValues);
        List<Map<String, Object>> matchedEvents = waitForMatchingEvents(instance, expectedKeyValues, waitTime);

        if (!matchedEvents.isEmpty()) {
            Map<String, Object> event = matchedEvents.get(0);
            System.out.println("\n✓ Successfully captured event:");
            System.out.println("  Type: " + event.get("event-type"));
            System.out.println("  Description: " + event.get("event-description"));
            System.out.println("=============================================\n");
            return event;
        }

        System.err.println("\n✗ No matching event found for: " + expectedKeyValues);
        System.out.println("=============================================\n");
        return null;
    }

    // Extract all matching events
    public List<Map<String, Object>> extractAllMatchingEvents(Map<String, String> expectedKeyValues,
                                                              String instance) {
        System.out.println("\n========== Extracting All Matching Events ==========");

        int waitTime = determineWaitTime(expectedKeyValues);
        List<Map<String, Object>> matchedEvents = waitForMatchingEvents(instance, expectedKeyValues, waitTime);

        System.out.println("✓ Captured " + matchedEvents.size() + " matching event(s)");
        System.out.println("===================================================\n");

        return matchedEvents;
    }

    // Assert that no matching event exists
    public void assertEventNotPresent(String instance, Map<String, String> expectedKeyValues) {
        System.out.println("\n========== Asserting Event NOT Present ==========");

        List<Map<String, Object>> matchedEvents = waitForMatchingEvents(
                instance, expectedKeyValues, DEFAULT_EVENT_WAIT_MS
        );

        if (!matchedEvents.isEmpty()) {
            throw new AssertionError(
                    "Unexpected event found. Expected no event matching: " + expectedKeyValues +
                            "\nBut found: " + matchedEvents.get(0)
            );
        }

        System.out.println("✓ Verified: No matching event found (as expected)");
        System.out.println("================================================\n");
    }

    // Get all captured events (for debugging)
    public List<Map<String, Object>> getAllEvents(String instance) {
        return captureIOSEvents(instance);
    }

    // Print all events for debugging
    public void printAllEvents(String instance) {
        List<Map<String, Object>> events = getAllEvents(instance);

        System.out.println("\n========== All Captured Events ==========");

        if (events.isEmpty()) {
            System.out.println("No events found!");
        } else {
            for (int i = 0; i < events.size(); i++) {
                Map<String, Object> event = events.get(i);
                System.out.println("\n--- Event " + (i + 1) + " ---");
                System.out.println("Type: " + event.get("event-type"));
                System.out.println("Description: " + event.get("event-description"));
                System.out.println("Element: " + event.get("event-element"));
            }
        }

        System.out.println("\nTotal events: " + events.size());
        System.out.println("=========================================\n");
    }

    // Clear logs
    public void clearLogs() {
        try {
            driver.manage().logs().get("syslog").getAll();
            System.out.println("✓ Logs cleared");
        } catch (Exception e) {
            System.err.println("Failed to clear logs: " + e.getMessage());
        }
    }
}