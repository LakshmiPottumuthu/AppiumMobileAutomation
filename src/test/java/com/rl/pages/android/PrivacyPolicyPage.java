package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PrivacyPolicyPage extends CommonPage {
    private AppiumDriver driver;

    //Locators
    @FindBy(xpath = "//android.webkit.WebView[@text=\"Terms & Conditions | Privacy Policy | Resume-Library.com\"]")
    WebElement privacyNoticeToCaliforniaResidentsText;


    public PrivacyPolicyPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickPrivacyNoticeToCaliforniaResidents() {
        AppiumUtils.waitAndClick("Privacy Notice to Californian Residents");
    }

    public void verifyPrivacyNoticeToCaliforniaResidents() {
        AppiumUtils.isElementDisplayed(privacyNoticeToCaliforniaResidentsText);
    }
}
