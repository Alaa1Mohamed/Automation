//package PageEvents;
//
//import Base.BaseTest;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.UIControlPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class PageEventsOFFTests extends BaseTest {
//
//    @BeforeClass
//    public void capturePageEvents() {
//        uiControlPage = new UIControlPage(getDriver());
//        mainPage = new MainPage(getDriver());
//    }
//    @Test(priority = 1)
//    public void checkUINavigationControllerStayTimeEventWhenMainPageIsDisplayed()  {
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Stay Time", 0);
//
//    }
//
//    @Test(priority = 2)
//    public void checkConfigurationPageStayTimeEventWhenMainPageIsDisplayed()  {
//        captureEvents.assertEventCount(capturedLogs, "SampleApp.ConfigurationViewController", "Stay Time", 0);
//
//    }
//
//    @Test(priority = 3)
//    public void checkUINavigationControllerLoadTimeEventWhenMainPageIsDisplayed()  {
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Load Time", 0);
//
//    }
//
//    @Test(priority = 4)
//    public void checkMainPageLoadTimeEventWhenMainPageIsDisplayed()  {
//        captureEvents.assertEventCount(capturedLogs, "Main Page VC", "Load Time", 0);
//
//    }
//
//    @Test(priority = 5)
//    public void checkUINavigationControllerStayTimeEventWhenClickingUIControlButton_LifeCycleOFF()  {
//        mainPage.clickUIControlBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Stay Time", 0);
//
//    }
//
//    @Test(priority = 6)
//    public void checkMainPageStayTimeEventWhenClickingUIControlButton_LifeCycleOFF()  {
//        captureEvents.assertEventCount(capturedLogs, "Main Page VC", "Stay Time", 0);
//    }
//
//    @Test(priority = 7)
//    public void checkUIControlPageLoadTimeEventWhenClickingUIControlButton_LifeCycleOFF()  {
//        captureEvents.assertEventCount(capturedLogs, "Controllers VC", "Load Time", 0);
//
//    }
//
//    @Test(priority = 8)
//    public void checkUIControlPageStayTimeEventWhenClickingBackFromUIControlButton_LifeCycleOFF()  {
//        uiControlPage.clickBackBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "Controllers VC", "Stay Time", 0);
//
//    }
//
//    @Test(priority = 9)
//    public void checkUINavigationControllerLoadTimeEventWhenClickingBackFromUIControlButton_LifeCycleOFF()  {
//        captureEvents.assertEventCount(capturedLogs, "UINavigationController", "Load Time", 0);
//
//    }
//
//    @Test(priority = 10)
//    public void checkMainPageLoadTimeEventWhenClickingBackFromUIControlButton_LifeCycleOFF()  {
//        captureEvents.assertEventCount(capturedLogs, "Main Page VC", "Load Time", 0);
//
//    }
//
//
//}
