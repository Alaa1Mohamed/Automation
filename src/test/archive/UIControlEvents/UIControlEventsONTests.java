//package UIControlEvents;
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
//public class UIControlEventsONTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUIControlScreen() {
//        uiControlPage = new UIControlPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickUIControlBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkUIControlEventWhenClickingColorTab()  {
//        uiControlPage.clickColorTab();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UICollectionView");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","Clicked on Position row: 1, sec: 0");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UICollectionView");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//
//    }
//
//    @Test(priority = 2)
//    public void checkUIControlEventWhenClickingSecondTab()  {
//        uiControlPage.clickSecondTab();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UISegmentedControl");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","Second");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UISegmentedControl");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 3)
//    public void checkUIControlEventWhenClickingSwitchBtn()  {
//        uiControlPage.clickSwitchBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UISwitch");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","Disabled");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UISwitch");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 4)
//    public void checkUIControlEventWhenClickingIncrementBtn()  {
//        uiControlPage.clickIncrementBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UIStepper");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","1.0");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UIStepper");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 5)
//    public void checkUIControlEventWhenClickingDecrementBtn()  {
//        uiControlPage.clickDecrementBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UIStepper");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","0.0");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UIStepper");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//    @Test(priority = 6)
//    public void checkUIControlEventWhenClickingPicker()  {
//        uiControlPage.clickPickerBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UITableView");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "UIControl");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueEquals(event, "event-description","Clicked on Position row: 0, sec: 0");
//
//        captureEvents.assertJsonValueEquals(event, "event-element", "UITableView");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Controllers VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//    }
//
//
//}
