package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class SettingsPage extends BasePage {

    private final By uiCustomTrace_field=By.xpath("//XCUIElementTypeTextField[@value=\"Set UI Trace Name\"]");
    private final By uiCustomTraceSend=By.xpath("//XCUIElementTypeButton[@name=\"Send\"]");
    private final By uiCustomTraceReset=By.xpath("//XCUIElementTypeButton[@name=\"Reset\"]");
    private final By back_btn=By.xpath("//XCUIElementTypeButton[@name=\"Back\"]");


    public SettingsPage(AppiumDriver driver) {
        super(driver);
    }


    public void startUICustomTrace(String text){
        click(uiCustomTraceReset);
        type(uiCustomTrace_field,text);
//        click(uiCustomTraceSend);
    }
    public void endUICustomTrace(){
        click(uiCustomTraceReset);
    }
    public void clickOnBackButton(){
        scrollAndClick(back_btn);
    }
}
