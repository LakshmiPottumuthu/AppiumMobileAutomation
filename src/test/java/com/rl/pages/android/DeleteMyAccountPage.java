package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteMyAccountPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    //Locators
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"I want to delete my account\"]")
    WebElement iWantToDeleteMyAccountButton;
    @FindBy(xpath = "//android.widget.Button[@text='DELETE']")
    WebElement deletePopup;
    @FindBy(xpath = "//android.widget.Button[@text=\"CANCEL\"]")
    WebElement cancelButton;

    public DeleteMyAccountPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickIWantToDeleteMyAccount() {
        AppiumUtils.waitAndClick(iWantToDeleteMyAccountButton);
    }

    public void clickDeleteButton() {
        AppiumUtils.waitAndClick(deletePopup);
    }

    public void clickCancelButton() {
        AppiumUtils.waitAndClick(cancelButton);
    }
    public void clickKeepMyAccount() { AppiumUtils.waitAndClick("Keep my account");}

}
