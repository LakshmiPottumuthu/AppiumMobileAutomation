package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import com.rl.utils.GesturesUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommonPage {

    //Locators
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"icon-button\"]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeOther[@name=\"icon-button\"]")
    WebElement closeIcon;
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"backButton\"]")
    WebElement backButton;
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"icon-button\"]")
    WebElement iconButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Remind me later\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"Remind me later\"]")
    WebElement remindMeLaterLink;


    private AppiumDriver driver;
    private WebDriverWait wait;

    public CommonPage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnBackButton() {
        AppiumUtils.waitAndClick(backButton);
    }
    public void clickOnIconButton() {
        AppiumUtils.waitAndClick(iconButton);
    }

    public void clickOnCloseIcon() {
        AppiumUtils.waitAndClick(closeIcon);
    }

    public void scrollToBottom() {
        GesturesUtils.scrollToElementByText(driver, "Privacy");
    }
    public void clickRemindMeLaterLink(){AppiumUtils.waitAndClick(remindMeLaterLink);}
}