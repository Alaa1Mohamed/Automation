package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class MainPage extends BasePage {

    private final By urlSession_btn = By.id("URLSession");

    private final By uiControl_btn = By.id("UIControl");
    private final By uiCustom_btn = By.id("UICustom");
    private final By userID_btn = By.id("User ID");
    private final By uiHang_btn = By.id("Hang");
    private final By settings_btn=By.id("Settings");
    private final By appendSession_btn =By.id("AppendSession");


    public MainPage(AppiumDriver driver) {
        super(driver);
    }

    public void clickURLSessionBtn(){
        click(urlSession_btn);

    }

    public void clickUIControlBtn(){
        click(uiControl_btn);

    }

    public void clickUICustomBtn(){
        click(uiCustom_btn);

    }

    public void clickUserIDBtn(){
        click(userID_btn);

    }

    public void clickUIHangBtn(){
        click(uiHang_btn);

    }

    public void clickOnAppendSessionBtn(){
        click(appendSession_btn);

    }
    public void clickOnSettingsButton(){
        click(settings_btn);
    }

}
