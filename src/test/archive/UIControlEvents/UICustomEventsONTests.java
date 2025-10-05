//package UIControlEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.UICustomPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class UICustomEventsONTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUICustomScreen() {
//        uiCustomPage = new UICustomPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickUICustomBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkUICustomEvent()  {
//        uiCustomPage.clickUICustomButton();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UICustom Button");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","UICustom Button");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UIButton");
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.UICustomViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//    }
//
//
//
//}
