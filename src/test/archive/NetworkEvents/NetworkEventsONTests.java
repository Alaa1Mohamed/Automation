//package NetworkEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.NetworkPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class NetworkEventsONTests extends BaseTest {
//    @BeforeClass
//    public void navigateToNetworkScreen() {
//        networkPage = new NetworkPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickURLSessionBtn();
//        captureEvents.captureEvents(instanceValue);
//
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkPostNetworkEvent()  {
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
//        captureEvents.assertEventCount(capturedLogs, "Network", "POST", 1);
//
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "POST");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-tid");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//    }
//
//    @Test(priority = 2)
//    public void checkGetNetworkEvent()  {
//        networkPage.clickGetBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "GET");
//        captureEvents.assertEventCount(capturedLogs, "Network", "GET", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "GET");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//    }
//
//
////    @Test(priority = 3)
////    public void checkUploadNetworkEvent()  {
////        networkPage.clickUploadBtn();
////        capturedLogs = captureEvents.captureEvents(instanceValue);
////
////        event = captureEvents.findJsonEvent(capturedLogs, "Network", "GET");
////        captureEvents.assertEventCount(capturedLogs, "Network", "GET", 1);
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "GET");
////        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////
////    }
////
////    @Test(priority = 4)
////    public void checkCustomNetworkEvent()  {
////        networkPage.clickCustomBtn();
////        capturedLogs = captureEvents.captureEvents(instanceValue);
////
////        captureEvents.assertEventCount(capturedLogs, "Network", "Session VC", 2);
////
////
////        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "POST");
////        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-tid");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////
////    }
//
//
//}
