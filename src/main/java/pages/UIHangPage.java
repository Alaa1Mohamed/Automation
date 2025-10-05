package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class UIHangPage extends BasePage {

    private final By hang250_btn = By.id("250 ms hang");
    private final By hang600_btn = By.id("600 ms hang");
    private final By hang5000_btn = By.id("5 sec hang");
    private final By noHang_btn = By.id("No Hang");
    private final By popupHang_btn = By.xpath("//XCUIElementTypeStaticText[@name=\"PopUp Hang\"]");
    private final By popupHangBack_btn = By.xpath("(//XCUIElementTypeStaticText[@name=\"Back\"])[2]");
    private final By popupHang600ms_btn = By.xpath("//XCUIElementTypeStaticText[@name=\"Hang600ms\"]");

    private final By back_btn=By.xpath("//XCUIElementTypeStaticText[@name=\"Back\"]");

    public UIHangPage(AppiumDriver driver) {
        super(driver);
    }


    public void click250msBtn(){
        click(hang250_btn);
    }
    public void click600msBtn(){
        click(hang600_btn);
    }

    public void click5000msBtn(){
        click(hang5000_btn);
    }

    public void clickNoHangBtn(){
        click(noHang_btn);
    }

    public void clickPopupHangBtn(){
        click(popupHang_btn);
    }

    public void clickPopupHangBackBtn(){
        click(popupHangBack_btn);
    }

    public void clickPopupHang600msBtn(){
        click(popupHang600ms_btn);
    }



    public void clickBackBtn(){
        click(back_btn);
    }
}
