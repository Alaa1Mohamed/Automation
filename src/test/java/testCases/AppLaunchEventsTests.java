package testCases;

import base.BaseTest;
import eventsHandler.EventAsserter;
import eventsHandler.ExpectedEventFinder;
import org.testng.annotations.Test;

public class AppLaunchEventsTests extends BaseTest {

    private static final String EXPECTED_EVENTS_PATH =
            "src/test/resources/expectedEventsSeclib3/expectedLaunchEvents.json";

    @Test(priority = 1, description = "Verify App Launched event is captured correctly")
    public void testAppLaunchedEvent() {
        keyValues.put("event-type", "Application");
        keyValues.put("event-description", "App launched");

        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
        System.out.println("Actual event " + actualEvent);

        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'App launched' event. " +
                            "Check if the app launched successfully"
            );
        }

        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        EventAsserter.assertEventMatches(actualEvent, expectedEvent);
    }

    @Test(priority = 2, description = "Verify App Launch event with element is captured correctly")
    public void testAppLaunchEvent() {
        // Clear previous values
        keyValues.clear();

        // Define expected key-value pairs
        keyValues.put("event-type", "Application");
        keyValues.put("event-element", "App Launch");

        // Capture actual event
        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);

        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'App Launch' event. " +
                            "Verify the event is being logged correctly."
            );
        }

        // Get expected event
        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        // Verify event matches expected
        EventAsserter.assertEventMatches(actualEvent, expectedEvent);
    }

}