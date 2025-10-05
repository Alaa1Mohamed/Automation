//package UIHangs;
//
//import Base.BaseTest;
//import org.testng.annotations.*;
//import pages.MainPage;
//import pages.UIHangPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class UIHangsONTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUICustomScreen() {
//        uiHangPage = new UIHangPage(getDriver());
//        mainPage = new MainPage(getDriver());
//    }
//
//    @BeforeMethod
//    public void navigateToUIHangScreen(){
//        mainPage.clickUIHangBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkHangDurationInStayTimeEventOf250ms()  {
//        uiHangPage.click250msBtn();
//        uiHangPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Stay Time", "SampleApp.UIHangViewController");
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
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.UIHangViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//        captureEvents.assertJsonValueNotEqualZero(event, "hang-duration");
//
//
//    }
//
//    @Test(priority = 2)
//    public void checkHangDurationInStayTimeEventOf600ms()  {
//        uiHangPage.click600msBtn();
//        uiHangPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Stay Time", "SampleApp.UIHangViewController");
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
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.UIHangViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//        captureEvents.assertJsonValueNotEqualZero(event, "hang-duration");
//
//
//    }
//    @Test(priority = 3)
//    public void checkHangDurationInStayTimeEventOf5000ms()  {
//        uiHangPage.click5000msBtn();
//        uiHangPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Stay Time", "SampleApp.UIHangViewController");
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
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.UIHangViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//        captureEvents.assertJsonValueNotEqualZero(event, "hang-duration");
//
//
//    }
//
//    @Test(priority = 4)
//    public void checkHangDurationInStayTimeEventWhenClickingNoHangBtn()  {
//        uiHangPage.clickNoHangBtn();
//        uiHangPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Stay Time", "SampleApp.UIHangViewController");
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
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.UIHangViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//        captureEvents.checkEventValueNotExist(event, "hang-duration");
//    }
//
//    @Test(priority = 5)
//    public void checkHangDurationInStayTimeEventOfPopup()  {
//        uiHangPage.clickPopupHangBtn();
//        uiHangPage.clickPopupHang600msBtn();
//        uiHangPage.clickPopupHangBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Stay Time", "SampleApp.MiniUIHangViewController");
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
//        captureEvents.assertJsonValueEquals(event, "page-name", "SampleApp.MiniUIHangViewController");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//        captureEvents.assertJsonValueNotEqualZero(event, "hang-duration");
//
//
//    }
//
//
//
//}
