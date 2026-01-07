package com.rl.pages.android;

import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    //Locators
    @FindBy(xpath = "//android.widget.EditText[@resource-id='ux_login_email_field']")
    WebElement usernameField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id='ux_login_password_field']")
    WebElement passwordField;
    @FindBy(xpath = "//android.widget.Button[@content-desc='Login']")
    WebElement loginButton;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Logout\"]")
    WebElement logoutButton;
    @FindBy(xpath = "//android.widget.Button[@content-desc='Submit']")
    WebElement submitButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_forgot_password_dismiss\"]")
    WebElement backToLogin;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"ux_register_continue_with_google-text\"]")
    WebElement googleSSOButton;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"ux_register_continue_with_google-text\"]")
    WebElement googleSSOEmailField;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_login_back\"]")
    WebElement backLink;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_forgot_password_email_field\"]")
    WebElement forgotEmailField;


    // Constructor
    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void enterUsername(String email) {
        AppiumUtils.clearAndEnterInput(usernameField, email);
    }

    public void enterPassword(String password) {
        AppiumUtils.clearAndEnterInput(passwordField, password);
    }

    public void clickLoginButton() {
        AppiumUtils.waitAndClick(loginButton);

    }

    public void clickSubmitButton() {
        AppiumUtils.waitAndClick(submitButton);
    }

    public void clickLogoutButton() {
        AppiumUtils.waitAndClick(logoutButton);
    }

    public void clickBackToLogin() {
        AppiumUtils.waitAndClick(backToLogin);

    }

    public void enterCredentialsAndLogin(String email, String password) {
        enterUsername(email);
        enterPassword(password);
        clickLoginButton();

    }

    public void clickEnterCredentialsAndClickCrossIcon(String email, String password) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(usernameField, email);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(usernameField,"example@gmail.com");


        AppiumUtils.clearClickAndEnterInput(passwordField, password);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(passwordField,"");

        clickLoginButton();
    }

    public void enterAndValidateLoginDetails(String email, String password, String... expectedMessages) {
        enterCredentialsAndLogin(email, password);
        for (String message : expectedMessages) {
            AppiumUtils.validatePageText(message);
        }
    }

    public void clickGoogleSSOButton(){
        AppiumUtils.waitAndClick(googleSSOButton);
    }

    public void enterEmailForSSO(String email){
        AppiumUtils.clearAndEnterInput(googleSSOEmailField, email);
    }

    public void clickBackLink(){
        AppiumUtils.waitAndClick(backLink);
    }
    public void enterEmailAddress(String email){
        AppiumUtils.clearAndEnterInput(forgotEmailField, email);
    }

}
