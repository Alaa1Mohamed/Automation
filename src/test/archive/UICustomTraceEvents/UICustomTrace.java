//package UICustomTraceEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.*;
//import pages.*;
//
//import static driver.DriverManager.getDriver;
//
//public class UICustomTrace extends BaseTest {
//    @BeforeClass
//    public void init(){
//        mainPage=new MainPage(getDriver());
//        settingsPage=new SettingsPage(getDriver());
//        networkPage=new NetworkPage(getDriver());
//        uiControlPage = new UIControlPage(getDriver());
//        uiCustomPage = new UICustomPage(getDriver());
//        captureEvents.captureEvents(instanceValue);
//    }
//    @BeforeMethod
//    public void startUICustomTrace(){
//        mainPage.clickOnSettingsButton();
//        settingsPage.startUICustomTrace("Billing");
//        settingsPage.clickOnBackButton();
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkNetworkEventWithinUICustomTrace(){
//        mainPage.clickURLSessionBtn();
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//        captureEvents.assertJsonValueEquals(event, "event-element", "POST");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "Test_TID_Value");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        networkPage.clickOnBackButton();
//        mainPage.clickOnSettingsButton();
//        settingsPage.endUICustomTrace();
//        settingsPage.clickOnBackButton();
//        mainPage.clickURLSessionBtn();
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//        captureEvents.assertJsonValueEquals(event, "event-element", "POST");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "Test_TID_Value");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//        captureEvents.checkEventValueNotExist(event,"event-group");
//        networkPage.clickOnBackButton();
//    }
//
//    @Test(priority = 2)
//    public void checkPageEventWithinUICustomTrace(){
//        mainPage.clickUIControlBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Stay Time");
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Controllers VC", "Load Time");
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        uiControlPage.clickBackBtn();
//        mainPage.clickOnSettingsButton();
//        settingsPage.endUICustomTrace();
//        settingsPage.clickOnBackButton();
//        mainPage.clickUIControlBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Stay Time");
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
//        captureEvents.checkEventValueNotExist(event,"event-group");
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Controllers VC", "Load Time");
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
//        captureEvents.checkEventValueNotExist(event,"event-group");
//        uiControlPage.clickBackBtn();
//
//
//    }
//    @Test(priority = 3)
//    public void checkUIControlEventWithinUICustomTrace(){
//        mainPage.clickUIControlBtn();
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        uiControlPage.clickBackBtn();
//        mainPage.clickOnSettingsButton();
//        settingsPage.endUICustomTrace();
//        settingsPage.clickOnBackButton();
//        mainPage.clickUIControlBtn();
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
//        captureEvents.checkEventValueNotExist(event,"event-group");
//        uiControlPage.clickBackBtn();
//
//    }
//
//    @Test(priority = 4)
//    public void checkUICustomEventWithinUICustomTrace(){
//        mainPage.clickUICustomBtn();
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        uiCustomPage.clickOnBackButton();
//        mainPage.clickOnSettingsButton();
//        settingsPage.endUICustomTrace();
//        settingsPage.clickOnBackButton();
//        mainPage.clickUICustomBtn();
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
//        captureEvents.checkEventValueNotExist(event,"event-group");
//        uiCustomPage.clickOnBackButton();
//
//    }
//
//    @Test(priority = 5)
//    public void checkDifferentEventsWithinUICustomTrace(){
//        mainPage.clickURLSessionBtn();
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
//
//        captureEvents.assertJsonValueEquals(event, "event-type", "Network");
//        captureEvents.assertJsonValueEquals(event, "device-orientation", "Portrait");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-transaction-id");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-timestamp");
//        captureEvents.assertJsonValueNotNull(event, "x-vf-trace-session-id");
//        captureEvents.assertJsonValueEquals(event, "x-vf-app-state", "Foreground");
//        captureEvents.assertJsonValueNotNull(event, "event-description");
//        captureEvents.assertJsonValueEquals(event, "event-element", "POST");
//        captureEvents.assertJsonValueEquals(event, "page-name", "Session VC");
//        captureEvents.assertJsonValueEquals(event, "subpage-name", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-trace-tid", "Test_TID_Value");
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-band", "NA");
//        captureEvents.assertJsonValueEquals(event, "x-vf-net-type", "WiFi");
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//        networkPage.clickOnBackButton();
//
//        mainPage.clickUIControlBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UINavigationController", "Stay Time");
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//        event = captureEvents.findJsonEvent(capturedLogs, "Controllers VC", "Load Time");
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//        uiControlPage.clickBackBtn();
//
//        mainPage.clickUICustomBtn();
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
//        captureEvents.assertJsonValueEquals(event, "event-group", "Billing");
//
//
//    }
//}
