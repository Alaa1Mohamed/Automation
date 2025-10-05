//package UIControlEvents;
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
//public class UIControlEventsOFFTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUIControlScreen() {
//        uiControlPage = new UIControlPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickUIControlBtn();
//        captureEvents.captureEvents(instanceValue);
//    }
//
//
//
//    @Test(priority = 1)
//    public void checkUIControlEventWhenClickingColorTab()  {
//        uiControlPage.clickColorTab();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UICollectionView", 0);
//
//    }
//
//    @Test(priority = 2)
//    public void checkUIControlEventWhenClickingSecondTab()  {
//        uiControlPage.clickSecondTab();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UISegmentedControl", 0);
//    }
//
//    @Test(priority = 3)
//    public void checkUIControlEventWhenClickingSwitchBtn()  {
//        uiControlPage.clickSwitchBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UISwitch", 0);
//
//    }
//
//    @Test(priority = 4)
//    public void checkUIControlEventWhenClickingIncrementBtn()  {
//        uiControlPage.clickIncrementBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UIStepper", 0);
//
//    }
//
//    @Test(priority = 5)
//    public void checkUIControlEventWhenClickingDecrementBtn()  {
//        uiControlPage.clickDecrementBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UIStepper", 0);
//
//    }
//
//    @Test(priority = 6)
//    public void checkUIControlEventWhenClickingPicker()  {
//        uiControlPage.clickPickerBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        captureEvents.assertEventCount(capturedLogs, "UIControl", "UITableView", 0);
//
//    }
//
//
//}
