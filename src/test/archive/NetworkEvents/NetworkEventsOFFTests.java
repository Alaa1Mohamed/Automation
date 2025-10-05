//package NetworkEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.NetworkPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class NetworkEventsOFFTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToNetworkScreen() {
//        networkPage = new NetworkPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickURLSessionBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//    @Test(priority = 1)
//    public void checkPostNetworkEvent()  {
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "Network", "POST", 0);
//    }
//
//    @Test(priority = 2)
//    public void checkGetNetworkEvent()  {
//        networkPage.clickGetBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "Network", "GET", 0);
//    }
//
////    @Test(priority = 3)
////    public void checkDownloadNetworkEvent()  {
////        networkPage.clickDownloadBtn();
////        capturedLogs = captureEvents.captureEvents(instanceValue);
////        captureEvents.assertEventCount(capturedLogs, "Network", "GET", 0);
////
////    }
////
////    @Test(priority = 4)
////    @Parameters({"Analytics","Verbose","instance"})
////    public void checkCustomNetworkEvent(@Optional("none") String analytics, @Optional("none") String verbose, @Optional("none") String instance)  {
////        networkPage.clickCustomBtn();
////        capturedLogs = captureEvents.captureEvents(instanceValue);
////
////        System.out.println("Events = " + capturedLogs);
////
////        if(analytics.equalsIgnoreCase("OFF") || verbose.equalsIgnoreCase("OFF") || instance.equalsIgnoreCase("instanceTwo")){
////            captureEvents.assertEventCount(capturedLogs, "Network", "POST", 0);
////
////        }
////        else {
////            captureEvents.assertEventCount(capturedLogs, "Network", "POST", 1);
////
////
////            event = captureEvents.findJsonEvent(capturedLogs, "Network", "Session VC");
////
////            captureEvents.assertJsonValueEquals(event, "event-type", "Network");
////            captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////            captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////            captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////            captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////            captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////            captureEvents.assertJsonValueNotNull(event, "event-description");
////
////            captureEvents.assertJsonValueNotNull(event, "event-element");
////            captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
////            captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////            captureEvents.assertJsonValueNotNull(event, "x-vf-trace-tid");
////            captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////            captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////            captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////        }
////
////    }
//
//
//}
