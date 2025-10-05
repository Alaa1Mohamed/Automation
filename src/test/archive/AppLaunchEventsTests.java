//import Base.BaseTest;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//
//public class AppLaunchEventsTests extends BaseTest {
//
//    @BeforeClass
//    public void captureLaunchEvents() {
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        System.out.println("captured "+ capturedLogs);
//
//    }
////    @AfterClass
////    public void printSessionID() {
////        captureEvents.printTheValueOf(event, "x-vf-trace-session-id");
////    }
//
//    @Test(priority = 1)
//    public void checkAppLaunchedEvent() {
//        event = captureEvents.findJsonEvent(capturedLogs, "Application", "App launched");
//
//        System.out.println("Event "+ event);
//        captureEvents.assertJsonValueEquals(event, "event-type", "Application");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description", "App launched");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "NA");
//        captureEvents.assertJsonValueEquals(event, "page-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-net-band");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-net-type");
//
//    }
//
//    @Test(priority = 2)
//    public void checkAppLaunchEvent()  {
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Application", "App Launch");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Application");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description" );
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "App Launch");
//        captureEvents.assertJsonValueEquals(event, "page-name", "NA");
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
////    public void checkAppSessionDidActivateEvent()  {
////        event = captureEvents.findJsonEvent(capturedLogs, "Application", "Application Session did activate");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Application");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueEquals(event, "event-description" ,"Application Session did activate");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "NA");
////        captureEvents.assertJsonValueEquals(event, "page-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////
////    }
////
////    @Test(priority = 4)
////    public void checkAppEntersForegroundEvent() {
////        event = captureEvents.findJsonEvent(capturedLogs, "Application", "Application enters foreground");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Application");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueEquals(event, "event-description" ,"Application enters foreground");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "NA");
////        captureEvents.assertJsonValueEquals(event, "page-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////
////    }
//
////    @Test(priority = 5)
////    public void checkLoadTimeUINavigationControllerEvent() {
////
////        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Load Time");
////
////        System.out.println("Event "+ event);
////        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description" );
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
////        captureEvents.assertJsonValueEquals(event, "page-name", "UINavigationController");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////
////    }
//
//    @Test(priority = 5)
//    public void checkLoadTimeSampleAppScreenEvent() {
//        event = captureEvents.findJsonEvent(capturedLogs, "SampleApp.ConfigurationViewController", "Load Time");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description" );
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.ConfigurationViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//    }
//
//}
