package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HeadersAndFootersPage {

    //Locators
    @FindBy(xpath = "//android.widget.Button[@text=\"Search Jobs\"]")
    WebElement searchJobsIcon;
    @FindBy(xpath = "//android.widget.Image[@text=\"Resume-Library\"]")
    WebElement appLogo;


    private AppiumDriver driver;

    public HeadersAndFootersPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void verifySearchJobsIcon() {
        AppiumUtils.isElementDisplayed(searchJobsIcon);
    }

    public void verifyAppLogo() {
        AppiumUtils.isElementDisplayed(appLogo);
    }
}
