package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class UIControlPage extends BasePage {

    private final By color_tab = By.xpath("//XCUIElementTypeCollectionView/XCUIElementTypeCell[2]/XCUIElementTypeOther");
    private final By second_tab = By.id("Second");
    private final By switch_btn = By.className("XCUIElementTypeSwitch");
    private final By increment_btn = By.id("Increment");
    private final By decrement_btn = By.id("Decrement");
    private final By picker_btn = By.xpath("//XCUIElementTypePickerWheel[@value=\"1. one\"][1]");
    private final By back_btn = By.xpath("//XCUIElementTypeButton[@name=\"Back\"]");

    public UIControlPage(AppiumDriver driver) {
        super(driver);
    }


    public void clickColorTab(){
        click(color_tab);

    }

    public void clickSecondTab(){
        click(second_tab);

    }

    public void clickSwitchBtn(){
        click(switch_btn);

    }

    public void clickIncrementBtn(){
        click(increment_btn);

    }

    public void clickDecrementBtn(){
        click(decrement_btn);

    }

    public void clickPickerBtn(){
        click(picker_btn);

    }
    public void clickBackBtn(){
        click(back_btn);

    }
}
