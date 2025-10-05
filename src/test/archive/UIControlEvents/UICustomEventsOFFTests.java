//package UIControlEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.UICustomPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class UICustomEventsOFFTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUICustomScreen() {
//        uiCustomPage = new UICustomPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickUICustomBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//
//    @Test(priority = 1)
//    public void checkUICustomEvent_LifeCycleOFF() {
//        uiCustomPage.clickUICustomButton();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UICustom Button",0);
//    }
//
//
//
//}
