package com.rl.pages.android;

import com.rl.testData.MySettingsPageData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ExtentReportManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MySettingsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    //Locators
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"oldPasswordInput\"]")
    WebElement oldPasswordField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"newPasswordInput\"]")
    WebElement newPasswordField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"confirmPasswordInput\"]")
    WebElement confirmPasswordField;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Save changes\"]")
    WebElement saveChangesBtn;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Change your password\"]")
    WebElement changeYourPasswordLnk;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Download my information\"]")
    WebElement downLoadMyInformationLnk;
    @FindBy(xpath = "(//android.widget.ToggleButton[@content-desc=\"Toggle password reveal\"])[1]")
    WebElement oldPasswordToggle;
    @FindBy(xpath = "(//android.widget.ToggleButton[@content-desc=\"Toggle password reveal\"])[2]")
    WebElement newPasswordToggle;
    @FindBy(xpath = "(//android.widget.ToggleButton[@content-desc=\"Toggle password reveal\"])[3]")
    WebElement confirmPasswordToggle;
    @FindBy(xpath = "//android.widget.Switch")
    WebElement profileVisibilityToggle;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Request my data\"]")
    WebElement requestMyDataLnk;

    // Constructor
    public MySettingsPage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    public void clickSaveChanges()
    {
        AppiumUtils.waitAndClick(saveChangesBtn);
    }
    public void enterOldPassword(String oldPassword)
    {
        AppiumUtils.clearAndEnterInput(oldPasswordField,oldPassword);
    }
    public void enterNewPassword(String newPassword)
    {
        AppiumUtils.clearAndEnterInput(newPasswordField,newPassword);
    }
    public void enterConfirmPassword(String confirmPassword)
    {
        AppiumUtils.clearAndEnterInput(confirmPasswordField,confirmPassword);
    }
    public void clickChangePassword()
    {
        AppiumUtils.waitAndClick(changeYourPasswordLnk);
    }
    public void clickDownloadMyInformation()
    {
        AppiumUtils.waitAndClick(downLoadMyInformationLnk);
    }
    public void clickRequestMyData()
    {
        AppiumUtils.waitAndClick(requestMyDataLnk);
    }
    public void enterAndValidateChangeYourPasswordDetails(String oldPasswordValue, String newPasswordValue, String confirmPasswordValue, String... expectedErrorMessage) {
        enterOldPassword(oldPasswordValue);
        enterNewPassword(newPasswordValue);
        enterConfirmPassword(confirmPasswordValue);
        clickSaveChanges();
        for (String message : expectedErrorMessage) {
            AppiumUtils.validatePageText(message);
        }
    }
    public void clickEnterPasswordDetailsAndClickCrossIcon(String oldPassword, String newPassword,String confirmPassword) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(oldPasswordField, oldPassword);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(oldPasswordField,"");

        AppiumUtils.clearClickAndEnterInput(newPasswordField, newPassword);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(newPasswordField,"");

        AppiumUtils.clearClickAndEnterInput(confirmPasswordField, confirmPassword);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(confirmPasswordField,"");
        clickSaveChanges();
        AppiumUtils.validatePageText(MySettingsPageData.PLEASE_ENTER_A_PASSWORD);

    }

    public void clickOnOldPasswordVisibilityToggle() {
        AppiumUtils.waitAndClick(oldPasswordToggle);
    }
    public void clickOnNewPasswordVisibilityToggle() {
        AppiumUtils.waitAndClick(newPasswordToggle);
    }
    public void clickOnConfirmPasswordVisibilityToggle() {
        AppiumUtils.waitAndClick(confirmPasswordToggle);
    }

    public void checkOldPasswordVisibilityToggleBehavior(String password) {
        enterOldPassword(password);
        ExtentReportManager.logInfo(String.format("Entered the Password: %s", password));

        AppiumUtils.validateFieldTextInvisible(oldPasswordField,password);
        ExtentReportManager.logInfo("Old Password is not visible to the user initially");

        clickOnOldPasswordVisibilityToggle();
        ExtentReportManager.logInfo("Clicked on old password visibility toggle");

        AppiumUtils.validateFieldText(oldPasswordField,password);
        ExtentReportManager.logInfo("Old Password is visible to the user after toggle");

    }
    public void checkNewPasswordVisibilityToggleBehavior(String password) {
        enterNewPassword(password);
        ExtentReportManager.logInfo(String.format("Entered the  New Password: %s", password));

        AppiumUtils.validateFieldTextInvisible(newPasswordField,password);
        ExtentReportManager.logInfo("New Password is not visible to the user initially");

        clickOnNewPasswordVisibilityToggle();
        ExtentReportManager.logInfo("Clicked on new password visibility toggle");

        AppiumUtils.validateFieldText(newPasswordField,password);
        ExtentReportManager.logInfo("New Password is visible to the user after toggle");

    }
    public void checkConfirmPasswordVisibilityToggleBehavior(String password) {
        enterConfirmPassword(password);
        ExtentReportManager.logInfo(String.format("Entered the Confirm Password: %s", password));

        AppiumUtils.validateFieldTextInvisible(confirmPasswordField,password);
        ExtentReportManager.logInfo("Confirm Password is not visible to the user initially");

        clickOnConfirmPasswordVisibilityToggle();
        ExtentReportManager.logInfo("Clicked on confirm password visibility toggle");

        AppiumUtils.validateFieldText(confirmPasswordField,password);
        ExtentReportManager.logInfo("Confirm Password is visible to the user after toggle");

    }
    public void clickProfileVisibilityToggle()
    {
        AppiumUtils.waitAndClick(profileVisibilityToggle);
    }
}
