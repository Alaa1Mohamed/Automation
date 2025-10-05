//import Base.BaseTest;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import pages.MainPage;
//import pages.NetworkPage;
//import pages.UIControlPage;
//import pages.UserIDPage;
//
//import static driver.DriverManager.getDriver;
//
//
//public class UserIDTests extends BaseTest {
//
//    @BeforeClass
//    public void navigateToUserIDScreen() {
//        userIDPage = new UserIDPage(getDriver());
//        networkPage = new NetworkPage(getDriver());
//        uiControlPage = new UIControlPage(getDriver());
//        mainPage = new MainPage(getDriver());
//        mainPage.clickUserIDBtn();
//        userIDPage.enterUserID("test");
//        userIDPage.clickSubmitBtn();
//        userIDPage.clickBackBtn();
////        System.out.println("Events " + captureEvents.captureEvents(instanceValue));
//    }
//
//    @AfterClass
//    public void getSessionID(){
//        captureEvents.printTheValueOf(event,"x-vf-trace-session-id");
//    }
//
//    @Test(priority = 1)
//    public void checkUserIDinPageEvents()  {
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "SampleApp.UserIdViewController", "Stay Time");
//
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08");
//
//    }
//    @Test(priority = 2)
//    public void checkUserIDinUIControlEvents()  {
//        mainPage.clickUIControlBtn();
//        uiControlPage.clickColorTab();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "UIControl", "UICollectionView");
//
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08");
//        uiControlPage.clickBackBtn();
//
//    }
//
//    @Test(priority = 3)
//    public void checkUserIDinNetworkEvents()  {
//        mainPage.clickURLSessionBtn();
//        networkPage.clickPostBtn();
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        System.out.println("Events = "+ capturedLogs);
//        event = captureEvents.findJsonEvent(capturedLogs, "Network", "POST");
//
//        captureEvents.assertJsonValueEquals(event, "x-vf-user-id", "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08");
//
//    }
//
//
//
//
//}
