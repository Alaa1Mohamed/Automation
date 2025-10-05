package eventsHandler;

import org.testng.Assert;
import utils.ConfigReader;

import java.io.IOException;
import java.util.*;

public class EventAsserter {

    private static final Set<String> dynamicKeys = loadDynamicKeys();

    private static Set<String> loadDynamicKeys() {
        try {
            List<String> keys = ConfigReader.loadJsonAsStringList(
                    "src/test/resources/eventsKeys/dynamicKeys.json"
            );
            return new HashSet<>(keys);
        } catch (IOException e) {
            System.err.println("Warning: Could not load dynamic keys. Using empty set.");
            return new HashSet<>();
        }
    }

    public static void assertEventMatches(Map<String, Object> actualEvent,
                                          Map<String, Object> expectedEvent) {
        // Validate inputs
        if (actualEvent == null) {
            Assert.fail("Actual event is null. No event was captured.");
        }

        if (expectedEvent == null) {
            Assert.fail("Expected event is null. Check your expected event configuration.");
        }

        List<String> mismatches = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        // Check each expected key
        for (Map.Entry<String, Object> entry : expectedEvent.entrySet()) {
            String key = entry.getKey();
            Object expectedValue = entry.getValue();
            Object actualValue = actualEvent.get(key);

            // Handle special cases
            String mismatch = validateKeyValue(key, expectedValue, actualValue);
            if (mismatch != null) {
                mismatches.add(mismatch);
            }
        }

        // Check for extra keys in actual event (optional warning)
        Set<String> extraKeys = new HashSet<>(actualEvent.keySet());
        extraKeys.removeAll(expectedEvent.keySet());
        if (!extraKeys.isEmpty()) {
            warnings.add("Additional keys found in actual event (not in expected): " + extraKeys);
        }

        // Report results
        if (!warnings.isEmpty()) {
            System.out.println("WARNINGS:\n" + String.join("\n", warnings));
        }

        if (!mismatches.isEmpty()) {
            String errorMessage = buildErrorMessage(mismatches, actualEvent, expectedEvent);
            Assert.fail(errorMessage);
        }

        System.out.println("Event validation passed successfully");
    }

    private static String validateKeyValue(String key, Object expectedValue, Object actualValue) {
        // Case 1: Expected to be not null
        if ("__not_null__".equals(expectedValue)) {
            if (actualValue == null) {
                return String.format("Key '%s' is expected to be not null but was null or missing", key);
            }
            return null;
        }

        // Case 2: Key is missing in actual event
        if (actualValue == null) {
            if (dynamicKeys.contains(key)) {
                return String.format("Dynamic key '%s' is missing in actual event", key);
            }
            return String.format("Key '%s' is missing in actual event", key);
        }

        // Case 3: Special handling for page-name (partial match)
        if ("page-name".equals(key)) {
            if (!actualValue.toString().contains(expectedValue.toString())) {
                return String.format("Key '%s' mismatch: expected to contain '%s', actual = '%s'",
                        key, expectedValue, actualValue);
            }
            return null;
        }

        // Case 4: Dynamic keys - only check presence, not value
        if (dynamicKeys.contains(key)) {
            System.out.println("Dynamic key '" + key + "' present with value: " + actualValue);
            return null;
        }

        // Case 5: Normal comparison
        if (!Objects.equals(expectedValue, actualValue)) {
            return String.format("Key '%s' mismatch: expected = '%s', actual = '%s'",
                    key, expectedValue, actualValue);
        }

        return null;
    }

    private static String buildErrorMessage(List<String> mismatches,
                                            Map<String, Object> actualEvent,
                                            Map<String, Object> expectedEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== EVENT VALIDATION FAILED ==========\n");
        sb.append("Mismatches found:\n");

        for (int i = 0; i < mismatches.size(); i++) {
            sb.append(String.format("%d. %s\n", i + 1, mismatches.get(i)));
        }

        sb.append("\n--- Expected Event ---\n");
        sb.append(formatEvent(expectedEvent));

        sb.append("\n--- Actual Event ---\n");
        sb.append(formatEvent(actualEvent));

        sb.append("\n============================================");

        return sb.toString();
    }

    private static String formatEvent(Map<String, Object> event) {
        StringBuilder sb = new StringBuilder();
        event.forEach((key, value) ->
                sb.append(String.format("  %s: %s\n", key, value))
        );
        return sb.toString();
    }

    // Assert that event matches multiple possible expected events
    public static void assertEventMatchesAny(Map<String, Object> actualEvent,
                                             List<Map<String, Object>> possibleExpectedEvents) {
        if (actualEvent == null) {
            Assert.fail("Actual event is null. No event was captured.");
        }

        List<String> allErrors = new ArrayList<>();

        for (int i = 0; i < possibleExpectedEvents.size(); i++) {
            try {
                assertEventMatches(actualEvent, possibleExpectedEvents.get(i));
                System.out.println("Event matched expected variant #" + (i + 1));
                return; // Success
            } catch (AssertionError e) {
                allErrors.add("Variant #" + (i + 1) + ": " + e.getMessage());
            }
        }

        // If we reach here, none matched
        Assert.fail("Event did not match any of the expected variants:\n" +
                String.join("\n\n", allErrors));
    }

    // Compare two events directly
    public static void assertEventsEqual(Map<String, Object> event1,
                                         Map<String, Object> event2,
                                         String message) {
        if (!Objects.equals(event1, event2)) {
            Assert.fail(message + "\nEvent1: " + event1 + "\nEvent2: " + event2);
        }
    }

    // Assert that a specific key has a specific value
    public static void assertEventKeyValue(Map<String, Object> event,
                                           String key,
                                           Object expectedValue) {
        if (event == null) {
            Assert.fail("Event is null");
        }

        Object actualValue = event.get(key);
        Assert.assertEquals(actualValue, expectedValue,
                String.format("Key '%s' value mismatch", key));
    }

    // Assert that a key exists in the event
    public static void assertEventContainsKey(Map<String, Object> event, String key) {
        if (event == null) {
            Assert.fail("Event is null");
        }

        Assert.assertTrue(event.containsKey(key),
                String.format("Event does not contain key '%s'. Available keys: %s",
                        key, event.keySet()));
    }
}
