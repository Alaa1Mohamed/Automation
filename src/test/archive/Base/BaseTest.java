//package Base;
//
//import com.google.gson.JsonObject;
//import driver.Driver;
//import org.openqa.selenium.By;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;
//import pages.*;
//
//import java.net.MalformedURLException;
//import java.time.Duration;
//import java.util.List;
//
//import static driver.DriverManager.getDriver;
//
//public class BaseTest {
//
//    protected CaptureEvents captureEvents;
//    protected MainPage mainPage;
//    protected NetworkPage networkPage;
//    protected ConfigPage configPage;
//    protected UIControlPage uiControlPage;
//    protected UICustomPage uiCustomPage;
//    protected UserIDPage userIDPage;
//    protected UIHangPage uiHangPage;
//
//    protected List<JsonObject> capturedLogs;
//    protected JsonObject event;
//    protected String instanceValue;
//    protected SettingsPage settingsPage;
//    protected AppendSessionPage appendSessionPage;
//
//
//
//
//
//
//    @BeforeClass
//    @Parameters({"Platform", "instance", "Setup", "Analytics", "LifeCycle", "Network", "UIHang", "Verbose", "Prod"})
//    public void setUp(String platform, String instance, @Optional("none") String setup,
//                      @Optional("none") String analytics, @Optional("none") String lifeCycle,@Optional("none") String network,
//                      @Optional("none") String uiHang,@Optional("none") String verbose,@Optional("none") String prod)
//            throws MalformedURLException {
//        Driver.initDriver(platform.toUpperCase());
//
//        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("JSON Setup (SecLib2)")));
//        System.out.println("Application started .. ");
//
//        configPage = new ConfigPage(getDriver());
//        captureEvents = new CaptureEvents(getDriver());
//        mainPage = new MainPage(getDriver());
//
//        this.instanceValue = instance;
//
//
//        if (setup.equalsIgnoreCase("json")) {
//            configPage.clickJsonSetupBtn();
//            configPage.clickMainPageBtn();
//        }
//        else if(setup.equalsIgnoreCase("setupBuilder")) {
//            if(analytics.equalsIgnoreCase("OFF")){
//                configPage.turnAnalyticsOFF();
//            }
//            if(lifeCycle.equalsIgnoreCase("OFF")){
//                configPage.turnLifeCycleOFF();
//            }
//            if(network.equalsIgnoreCase("ON")){
//                configPage.turnNetworkON();
//            }
//            if(uiHang.equalsIgnoreCase("OFF")){
//                configPage.turnUIHangOFF();
//            }
//            if(verbose.equalsIgnoreCase("OFF")){
//                configPage.clickVerboseOFFBtn();
//            }
//            if(prod.equalsIgnoreCase("True")){
//                configPage.clickProdBtn();
//            }
//
//
//            configPage.clickSetupBuilderBtn();
//            configPage.clickMainPageBtn();
//        }
//
//
//
//    }
//
//    @AfterClass
//    public void tearDown() {
//        Driver.quitDriver();
//
//    }
//
//
//
//}
