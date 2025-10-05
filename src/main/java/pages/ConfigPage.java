package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ConfigPage extends BasePage {

    private final By Analytics_OFFToggle = By.xpath("(//XCUIElementTypeButton[@name=\"OFF\"])[1]");
    private final By Network_ONToggle =By.xpath("(//XCUIElementTypeButton[@name=\"ON\"])[2]");
    private final By LifeCycle_OFFToggle =By.xpath("(//XCUIElementTypeButton[@name=\"OFF\"])[3]");
    private final By UIHang_OFFToggle = By.xpath("(//XCUIElementTypeButton[@name=\"OFF\"])[4]");
    private final By networkDetails_btn = By.xpath("(//XCUIElementTypeButton[@name=\"ON\"])[5]");

    private final By jsonSetup_Btn = By.id("JsonSetup_Button");
    private final By verboseOFF_Btn = By.xpath("(//XCUIElementTypeButton[@name=\"OFF\"])[7]");
    private final By prod_Btn = By.id("PROD");
    private final By setupBuilder_Btn = By.id("SetupBuilder_Button");
    private final By mainPage_Btn = By.xpath("//XCUIElementTypeButton[@name=\"Main Screen\"]");

    public ConfigPage(AppiumDriver driver) {
        super(driver);
    }

    public void turnAnalyticsOFF() {
        click(Analytics_OFFToggle);
    }

    public void turnNetworkON() {
        click(Network_ONToggle);
    }

    public void turnUIHangOFF() {
        click(UIHang_OFFToggle);
    }

    public void clickJsonSetupBtn() {
        click(jsonSetup_Btn);
    }

    public void turnLifeCycleOFF() {
        click(LifeCycle_OFFToggle);
    }

    public void clickProdBtn() {
        click(prod_Btn);
    }

    public void clickVerboseOFFBtn() {
        scrollAndClick(verboseOFF_Btn);
    }

    public void clickMainPageBtn() {
        click(mainPage_Btn);
    }

    public void clickSetupBuilderBtn() {
        click(setupBuilder_Btn);
    }

    public void turnONNetworkDetailsBtn() {
        click(networkDetails_btn);
    }


}
