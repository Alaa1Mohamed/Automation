package base;

import com.google.gson.JsonObject;
import core.DriverManager;
import eventsHandler.CaptureEvents;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pages.*;
import utils.ScreenshotUtil;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseTest {

    protected AppiumDriver driver;
    protected String instance;

    // Pages
    protected ConfigPage configPage;
    protected MainPage mainPage;
    protected NetworkPage networkPage;
    protected UIControlPage uiControlPage;
    protected UICustomPage uiCustomPage;
    protected UserIDPage userIDPage;
    protected UIHangPage uiHangPage;
    protected SettingsPage settingsPage;

    // Event handling
    protected CaptureEvents captureEvents;

    // Event tracking
    protected Map<String, String> keyValues;
    protected Map<String, Object> actualEvent;
    protected Map<String, Object> expectedEvent;
    protected List<JsonObject> capturedLogs;
    protected JsonObject event;

    @BeforeMethod(alwaysRun = true)
    @Parameters({"instance", "Setup", "Analytics", "LifeCycle", "Network", "UIHang", "Verbose", "Prod"})
    public void setUp(@Optional("default") String instance,
                      @Optional("none") String setup,
                      @Optional("none") String analytics,
                      @Optional("none") String lifeCycle,
                      @Optional("none") String network,
                      @Optional("none") String uiHang,
                      @Optional("none") String verbose,
                      @Optional("none") String prod) {

        // Initialize iOS driver
        DriverManager.initializeIOSDriver();
        driver = DriverManager.getDriver();
        this.instance = instance;
        this.keyValues = new HashMap<>();

        // Wait for app to load
        waitForAppToLoad();

        // Initialize page objects
        initializePages();

        // Initialize capture events
        captureEvents = new CaptureEvents(driver);

        // Apply setup configuration
        applySetupConfiguration(setup, analytics, lifeCycle, network, uiHang, verbose, prod);
    }

    private void waitForAppToLoad() {
        try {
            // Check if driver is initialized
            if (driver == null) {
                throw new RuntimeException("Driver is null. Failed to initialize iOS driver.");
            }

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//XCUIElementTypeStaticText[@name=\"JSON Setup (SecLib2)\"]")
            ));
            System.out.println("Application loaded successfully");
        } catch (Exception e) {
            System.err.println("Failed to wait for app to load: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    private void initializePages() {
        configPage = new ConfigPage(driver);
        networkPage = new NetworkPage(driver);
        mainPage = new MainPage(driver);
        uiControlPage = new UIControlPage(driver);
        uiCustomPage = new UICustomPage(driver);
        userIDPage = new UserIDPage(driver);
        uiHangPage = new UIHangPage(driver);
        settingsPage = new SettingsPage(driver);
    }

    private void applySetupConfiguration(String setup, String analytics, String lifeCycle,
                                         String network, String uiHang, String verbose, String prod) {
        if ("json".equalsIgnoreCase(setup)) {
            configPage.clickJsonSetupBtn();
            configPage.clickMainPageBtn();
        } else if ("setupBuilder".equalsIgnoreCase(setup)) {
            applyOptionalConfigs(analytics, lifeCycle, network, uiHang, verbose, prod);
            configPage.clickSetupBuilderBtn();
            configPage.clickMainPageBtn();
        }
    }

    private void applyOptionalConfigs(String analytics, String lifeCycle, String network,
                                      String uiHang, String verbose, String prod) {
        if ("OFF".equalsIgnoreCase(analytics)) {
            configPage.turnAnalyticsOFF();
        }
        if ("OFF".equalsIgnoreCase(lifeCycle)) {
            configPage.turnLifeCycleOFF();
        }
        if ("ON".equalsIgnoreCase(network)) {
            configPage.turnNetworkON();
        }
        if ("OFF".equalsIgnoreCase(uiHang)) {
            configPage.turnUIHangOFF();
        }
        if ("OFF".equalsIgnoreCase(verbose)) {
            configPage.clickVerboseOFFBtn();
        }
        if ("TRUE".equalsIgnoreCase(prod)) {
            configPage.clickProdBtn();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            // Take screenshot on failure
            if (result.getStatus() == ITestResult.FAILURE) {
                ScreenshotUtil.captureScreenshot(driver, result.getName());
                System.err.println("Test failed: " + result.getName());
                System.err.println("Failure reason: " + result.getThrowable().getMessage());
            }
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        } finally {
            // Quit driver safely
            DriverManager.quitDriver();
        }
    }
}