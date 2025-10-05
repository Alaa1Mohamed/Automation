package testCases.NetworkEventsTestCases;

import base.BaseTest;
import eventsHandler.EventAsserter;
import eventsHandler.ExpectedEventFinder;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;


public class NetworkEventsONTests extends BaseTest {
    @BeforeMethod
    public void navigateToNetworkScreen() {
        mainPage.clickURLSessionBtn();
    }

    private static final String EXPECTED_EVENTS_PATH =
            "src/test/resources/expectedEventsSeclib1/expectedNetworkEvents.json";

    @Test(priority = 1)
    public void checkPostNetworkEvent() {
        networkPage.clickPostBtn();
        keyValues.put("event-type", "Network");
        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'Network' event. "
            );
        }

        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        EventAsserter.assertEventMatches(actualEvent, expectedEvent);
    }


    @Test(priority = 2)
    public void checkGetNetworkEvent() {
        networkPage.clickGetBtn();
        keyValues.put("event-element", "GET");
        keyValues.put("event-type", "Network");
        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'Network' event. "
            );
        }

        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        EventAsserter.assertEventMatches(actualEvent, expectedEvent);

    }


    @Test(priority = 3)
    public void checkDownloadNetworkEvent() {
        networkPage.clickDownloadBtn();
        keyValues.put("event-element", "GET");
        keyValues.put("event-type", "Network");
        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'Network' event. "
            );
        }

        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        EventAsserter.assertEventMatches(actualEvent, expectedEvent);


    }

    @Test(priority = 4)
    public void checkCustomNetworkEvent() {
        networkPage.clickCustomBtn();
        keyValues.put("event-element", "POST");
        keyValues.put("event-type", "Network");
        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
        if (actualEvent == null) {
            throw new AssertionError(
                    "Failed to capture 'Network' event. "
            );
        }

        try {
            expectedEvent = ExpectedEventFinder.getExpectedEvent(EXPECTED_EVENTS_PATH, keyValues);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load expected event", e);
        }

        EventAsserter.assertEventMatches(actualEvent, expectedEvent);


    }


}
