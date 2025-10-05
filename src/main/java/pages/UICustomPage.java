package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class UICustomPage extends BasePage {

    private final By UICustomBtn = By.xpath("//XCUIElementTypeStaticText[@name=\"UICustom Button\"]");
    private final By back_btn=By.xpath("//XCUIElementTypeButton[@name=\"Back\"]");

    public UICustomPage(AppiumDriver driver) {
        super(driver);
    }


    public void clickUICustomButton(){
        click(UICustomBtn);

    }
    public void clickOnBackButton(){
        click(back_btn);

    }
}
