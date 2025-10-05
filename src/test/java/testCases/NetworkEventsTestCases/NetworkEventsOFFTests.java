package testCases.NetworkEventsTestCases;

import base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NetworkEventsOFFTests extends BaseTest {

    @BeforeMethod
    public void navigateToNetworkScreen() {
        mainPage.clickURLSessionBtn();
    }

    @Test(priority = 1)
    public void checkPostNetworkEventWhenNetworkIsOFF()  {
        networkPage.clickPostBtn();
        keyValues.put("event-type", "Network");
        captureEvents.assertEventNotPresent(instance, keyValues);

    }

    @Test(priority = 2)
    public void checkGetNetworkEventWhenNetworkIsOFF()  {
        networkPage.clickGetBtn();
        keyValues.put("event-type", "Network");
        captureEvents.assertEventNotPresent(instance, keyValues);
    }

    @Test(priority = 3)
    public void checkDownloadNetworkEventWhenNetworkIsOFF()  {
        networkPage.clickDownloadBtn();
        keyValues.put("event-type", "Network");
        captureEvents.assertEventNotPresent(instance, keyValues);

    }

//    @Test(priority = 4)
//    public void checkCustomNetworkEventWhenNetworkIsOFF() throws IOException {
//        networkPage.clickCustomBtn();
//        keyValues.put("event-element", "POST");
//        keyValues.put("event-type", "Network");
//        actualEvent = captureEvents.extractSingleEvent(keyValues, instance);
//        expectedEvent = ExpectedEventFinder.getExpectedEvent(
//                "src/test/resources/expectedEventsSeclib1/expectedNetworkEvents.json",
//                keyValues
//        );
//
//        EventAsserter.assertEventMatches(actualEvent, expectedEvent);
//
//
//    }


}
