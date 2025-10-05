//package PageEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.UIControlPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class PageEventsONTests extends BaseTest {
//
//    @BeforeClass
//    public void capturePageEvents() {
//        uiControlPage = new UIControlPage(getDriver());
//        mainPage = new MainPage(getDriver());
//    }
//
//
//    @AfterClass
//    public void getSessionID() {
//        captureEvents.printTheValueOf(event, "x-vf-trace-session-id");
//    }
//
////    @Test(priority = 1)
////    public void checkUINavigationControllerStayTimeEventWhenMainPageIsDisplayed()  {
////        capturedLogs = captureEvents.captureEvents(instanceValue);
////        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Stay Time");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "Stay Time");
////        captureEvents.assertJsonValueEquals(event, "page-name", "UINavigationController");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////    }
//
//    @Test(priority = 1)
//    public void checkConfigurationPageStayTimeEventWhenMainPageIsDisplayed() {
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "SampleApp.ConfigurationViewController", "Stay Time");
//        captureEvents.assertEventCount(capturedLogs, "SampleApp.ConfigurationViewController", "Stay Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Stay Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.ConfigurationViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 2)
//    public void checkUINavigationControllerLoadTimeEventWhenMainPageIsDisplayed() {
//        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Load Time");
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Load Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "UINavigationController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 3)
//    public void checkMainPageLoadTimeEventWhenMainPageIsDisplayed() {
//        event = captureEvents.findJsonEvent(capturedLogs, "Main Page VC", "Load Time");
//        captureEvents.assertEventCount(capturedLogs, "Main Page VC", "Load Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Main Page VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 4)
//    public void checkUINavigationControllerStayTimeEventWhenClickingUIControlButton() {
//        mainPage.clickUIControlBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        System.out.println("Captured Logs "+capturedLogs);
//        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Stay Time");
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Stay Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Stay Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "UINavigationController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 5)
//    public void checkMainPageStayTimeEventWhenClickingUIControlButton() {
//        event = captureEvents.findJsonEvent(capturedLogs, "Main Page VC", "Stay Time");
//        captureEvents.assertEventCount(capturedLogs, "Main Page VC", "Stay Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Stay Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Main Page VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 6)
//    public void checkUIControlPageLoadTimeEventWhenClickingUIControlButton() {
//        event = captureEvents.findJsonEvent(capturedLogs, "Controllers VC", "Load Time");
//        captureEvents.assertEventCount(capturedLogs, "Controllers VC", "Load Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 6)
//    public void checkUIControlPageStayTimeEventWhenClickingBackFromUIControlButton() {
//        uiControlPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        System.out.println("Captured Logs "+capturedLogs);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Controllers VC", "Stay Time");
//        captureEvents.assertEventCount(capturedLogs, "Controllers VC", "Stay Time", 1);
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "Stay Time");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
////    @Test(priority = 9)
////    public void checkUINavigationControllerLoadTimeEventWhenClickingBackFromUIControlButton()  {
////        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Load Time");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
////        captureEvents.assertJsonValueEquals(event, "page-name", "UINavigationController");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////    }
////
////    @Test(priority = 10)
////    public void checkMainPageLoadTimeEventWhenClickingBackFromUIControlButton()  {
////        event = captureEvents.findJsonEvent(capturedLogs, "Main Page VC", "Load Time");
////
////        captureEvents.assertJsonValueEquals(event, "event-type", "Page");
////        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
////        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
////        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
////        captureEvents.assertJsonValueNotNull(event, "event-description");
////
////        captureEvents.assertJsonValueEquals(event, "event-element", "Load Time");
////        captureEvents.assertJsonValueEquals(event, "page-name", "Main Page VC");
////        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
////        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
////    }
//
//
//}
