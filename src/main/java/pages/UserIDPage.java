package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class UserIDPage extends BasePage {

    private final By UserID_et = By.className("XCUIElementTypeTextField");
    private final By submit_btn = By.xpath("//XCUIElementTypeStaticText[@name=\"Submit\"]");
    private final By back_btn=By.xpath("//XCUIElementTypeStaticText[@name=\"Back\"]");

    public UserIDPage(AppiumDriver driver) {
        super(driver);
    }


    public void enterUserID(String userID){
        type(UserID_et, userID);

    }
    public void clickSubmitBtn(){
        click(submit_btn);
    }
    public void clickBackBtn(){
        click(back_btn);
    }
}
