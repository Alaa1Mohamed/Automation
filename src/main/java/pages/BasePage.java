package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait longWait;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ========== Element Interaction Methods ==========

    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    protected void type(By locator, String text) {
        WebElement element = findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return findElement(locator).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    // ========== Wait Methods ==========

    protected void waitForElementToBeVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitForElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForElementWithLongTimeout(By locator) {
        longWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ========== Scroll Methods ==========

    protected void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, String> scrollObject = new HashMap<>();
        scrollObject.put("direction", "down");
        js.executeScript("mobile: scroll", scrollObject);
    }

    protected void scrollUp() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, String> scrollObject = new HashMap<>();
        scrollObject.put("direction", "up");
        js.executeScript("mobile: scroll", scrollObject);
    }

    protected void scrollToElement(By locator) {
        boolean elementFound = false;
        int maxScrollAttempts = 10;
        int scrollAttempts = 0;

        while (!elementFound && scrollAttempts < maxScrollAttempts) {
            try {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    elementFound = true;
                }
            } catch (Exception e) {
                scrollDown();
                scrollAttempts++;
            }
        }

        if (!elementFound) {
            throw new RuntimeException("Element not found after " + maxScrollAttempts + " scroll attempts: " + locator);
        }
    }

    protected void scrollAndClick(By locator) {
        scrollToElement(locator);
        click(locator);
    }

    // ========== iOS Specific Methods ==========

    protected void scrollToElementByName(String elementName) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, String> scrollObject = new HashMap<>();
        scrollObject.put("name", elementName);
        scrollObject.put("direction", "down");
        js.executeScript("mobile: scroll", scrollObject);
    }

    protected void swipeLeft() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, String> swipeObject = new HashMap<>();
        swipeObject.put("direction", "left");
        js.executeScript("mobile: swipe", swipeObject);
    }

    protected void swipeRight() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, String> swipeObject = new HashMap<>();
        swipeObject.put("direction", "right");
        js.executeScript("mobile: swipe", swipeObject);
    }

    // ========== Utility Methods ==========

    protected void hideKeyboard() {
        try {
            ((io.appium.java_client.ios.IOSDriver) driver).hideKeyboard();
        } catch (Exception e) {
            System.out.println("Keyboard already hidden or not present");
        }
    }

    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread was interrupted", e);
        }
    }
}
