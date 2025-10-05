package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class NetworkPage extends BasePage {

    private final By post_btn = By.id("POST");
    private final By get_btn = By.id("GET");
    private final By download_btn = By.id("DOWNLOAD");
    private final By custom_btn = By.id("CUSTOM");
    private final By back_btn = By.xpath("//XCUIElementTypeButton[@name=\"Back\"]");

    public NetworkPage(AppiumDriver driver) {
        super(driver);
    }


    public void clickPostBtn() {
        click(post_btn);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickGetBtn() {
        click(get_btn);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void clickCustomBtn() {
        click(custom_btn);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void clickDownloadBtn() {
        click(download_btn);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickOnBackButton() {
        click(back_btn);
    }
}
