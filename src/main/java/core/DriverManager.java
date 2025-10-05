package core;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    private static void setDriver(AppiumDriver driverInstance) {
        driver.set(driverInstance);
    }

    public static void initializeIOSDriver() {
        System.out.println("Starting iOS driver initialization...");

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "iOS");
        caps.setCapability("platformVersion", "17.4");
        caps.setCapability("deviceName", "iPhone");
        caps.setCapability("automationName", "XCUITest");
        caps.setCapability("bundleId", "com.SecLib.SampleApppp");
        caps.setCapability("noReset", false);
        caps.setCapability("autoAcceptAlerts", true);
        caps.setCapability("showIOSLog", true);
        caps.setCapability("showXcodeLog", true);
        caps.setCapability("webkitResponseTimeout", 60000);

        System.setProperty("webdriver.http.factory", "jdk-http-client");

        try {
            System.out.println("Connecting to Appium at http://127.0.0.1:4723");
            AppiumDriver iosDriver = new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
            iosDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // ✅ Important: Save the driver!
            setDriver(iosDriver);
            System.out.println("iOS driver initialized successfully");

        } catch (MalformedURLException e) {
            System.err.println("Invalid Appium URL: " + e.getMessage());
            throw new RuntimeException("Invalid Appium server URL", e);
        } catch (Exception e) {
            System.err.println("Failed to initialize iOS driver: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize iOS driver", e);
        }
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
            System.out.println("Driver quit successfully");
        }
    }
}