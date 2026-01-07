package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    //Locators
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"My Profile\"]")
    WebElement myProfile;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"My Settings\"]")
    WebElement mySettings;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Logout\"]")
    WebElement logOut;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Delete my account\"]")
    WebElement deleteMyAccount;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"button-text\"]")
    WebElement registerAnAccount;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Login\"]")
    WebElement login;


    // Constructor
    public AccountPage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    public void clickLogoutButton()
    {
        AppiumUtils.waitAndClick(logOut);
    }
    public void clickDeleteMyAccount() {AppiumUtils.waitAndClick(deleteMyAccount);}
    public void verifyAccountPageSectionsAsaLoggedInUser() {
        AppiumUtils.isElementDisplayed(deleteMyAccount);
        AppiumUtils.isElementDisplayed(logOut);
        AppiumUtils.isElementDisplayed(myProfile);
        AppiumUtils.isElementDisplayed(mySettings);

    }
    public void verifyAccountPageSectionsAsaLoggedOutUser() {
        AppiumUtils.isElementDisplayed(registerAnAccount);
        AppiumUtils.isElementDisplayed(login);
    }
    public void clickOnMyProfile() {
        AppiumUtils.waitAndClick(myProfile);
    }
    public void clickOnMySettings() {
        AppiumUtils.waitAndClick(mySettings);
    }
    public void clickLogin(){
        AppiumUtils.waitAndClick(login);
    }
    public void clickRegisterAnAccount(){
        AppiumUtils.waitAndClick(registerAnAccount);
    }
}
