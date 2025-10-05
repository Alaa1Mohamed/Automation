package eventsHandler;

import utils.ConfigReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExpectedEventFinder {

    public static Map<String, Object> getExpectedEvent(String filePath,
                                                       Map<String, String> expectedKeyValues) {
        try {
            List<Map<String, Object>> expectedEvents = ConfigReader.loadJsonAsList(filePath);

            // Filter events that match all specified key-value pairs
            List<Map<String, Object>> matchingEvents = expectedEvents.stream()
                    .filter(event -> matchesAllKeyValues(event, expectedKeyValues))
                    .collect(Collectors.toList());

            if (matchingEvents.isEmpty()) {
                throw new RuntimeException(
                        String.format("No expected event found in file '%s' matching keys: %s",
                                filePath, expectedKeyValues)
                );
            }

            if (matchingEvents.size() > 1) {
                System.out.println("WARNING: Multiple matching events found. Using the first one.");
            }

            Map<String, Object> foundEvent = matchingEvents.get(0);
            System.out.println("Found expected event: " +
                    foundEvent.get("event-type") + " - " +
                    foundEvent.get("event-description"));

            return foundEvent;

        } catch (IOException e) {
            throw new RuntimeException(
                    String.format("Failed to load expected events from file: %s. Error: %s",
                            filePath, e.getMessage()), e
            );
        }
    }

    private static boolean matchesAllKeyValues(Map<String, Object> event,
                                               Map<String, String> expectedKeyValues) {
        return expectedKeyValues.entrySet().stream()
                .allMatch(kv -> {
                    Object eventValue = event.get(kv.getKey());
                    return eventValue != null && eventValue.toString().equals(kv.getValue());
                });
    }

    // Get all events from file
    public static List<Map<String, Object>> getAllExpectedEvents(String filePath) {
        try {
            return ConfigReader.loadJsonAsList(filePath);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load expected events from file: " + filePath, e
            );
        }
    }

    // Get events by type
    public static List<Map<String, Object>> getExpectedEventsByType(String filePath,
                                                                    String eventType) {
        try {
            List<Map<String, Object>> allEvents = ConfigReader.loadJsonAsList(filePath);
            return allEvents.stream()
                    .filter(event -> eventType.equals(event.get("event-type")))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load expected events from file: " + filePath, e
            );
        }
    }

    // Print all events from file (for debugging)
    public static void printAllExpectedEvents(String filePath) {
        try {
            List<Map<String, Object>> events = ConfigReader.loadJsonAsList(filePath);
            System.out.println("\n========== Expected Events in " + filePath + " ==========");
            events.forEach(event -> {
                System.out.println("Event Type: " + event.get("event-type"));
                System.out.println("Event Description: " + event.get("event-description"));
                System.out.println("---");
            });
            System.out.println("Total expected events: " + events.size());
            System.out.println("========================================\n");
        } catch (IOException e) {
            System.err.println("Failed to load events: " + e.getMessage());
        }
    }
}
