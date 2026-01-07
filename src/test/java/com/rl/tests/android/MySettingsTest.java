package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.CommonPageData;
import com.rl.testData.MySettingsPageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import com.rl.utils.GenericUtils;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;
import java.io.IOException;
import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;

public class MySettingsTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;
    private RegisterCandidatePage registerCandidatePage;
    private AccountPage accountPage;
    private MySettingsPage mySettingsPage;
    private CommonPage commonPage;

    String password = ConfigLoader.getPassword();

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        mySettingsPage = new MySettingsPage(getDriver());
        commonPage = new CommonPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        accountPage = new AccountPage(getDriver());
        // Skip launching the app for the first test method
        if (isFirstTest) {
            isFirstTest = false;  // Set to false after the first test, skipping app launch
        } else {
            // For subsequent tests, launch the app
            AppiumUtils.restartAppWithClearedData(getDriver());
            AppiumUtils.startAppActivity(getDriver());
        }
        AppiumUtils.initializeWait(getDriver());
        frameLayout = AppiumUtils.getContentFrame();
        AppiumUtils.verifyFrameLayout(frameLayout);
        commonPage.clickRemindMeLaterLink();
    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerAsCandidateAndChangePasswordValidation(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate");
        homePage.clickAccountButton();
        ExtentReportManager.logInfo("clicked on Profile button");
        accountPage.clickOnMySettings();
        ExtentReportManager.logInfo("clicked on My Settings link");
        AppiumUtils.validatePageText(MySettingsPageData.YOUR_PROFILE_VISIBILITY_TXT,
                MySettingsPageData.CHANGE_YOUR_PASSWORD_TXT,MySettingsPageData.MANAGE_EMAIL_PREFERENCES_TXT,
                MySettingsPageData.DOWNLOAD_MY_INFORMATION_TXT,MySettingsPageData.DELETE_MY_ACCOUNT_TXT,MySettingsPageData.YOUR_PROFILE_VISIBILITY_DESCRIPTION);
        ExtentReportManager.logInfo("validated the Settings page text");
        mySettingsPage.clickProfileVisibilityToggle();
        ExtentReportManager.logInfo("clicked on profile visibility toggle");
        AppiumUtils.validatePageText(MySettingsPageData.YOUR_PROFILE_VISIBILITY_HIDDEN_DESCRIPTION);
        ExtentReportManager.logInfo("validated the profile visibility hidden description");
        mySettingsPage.clickProfileVisibilityToggle();
        ExtentReportManager.logInfo("clicked on profile visibility toggle");
        AppiumUtils.validatePageText(MySettingsPageData.YOUR_PROFILE_VISIBILITY_DESCRIPTION);
        ExtentReportManager.logInfo("validated the profile visibility description");
        mySettingsPage.clickChangePassword();
        ExtentReportManager.logInfo("clicked on Change your password link");
        AppiumUtils.validatePageText(MySettingsPageData.CHANGE_YOUR_PASSWORD_TXT,MySettingsPageData.CHANGE_YOUR_PASSWORD_DESCRIPTION,
                                      MySettingsPageData.MINIMUM_6_CHARACTERS_TXT);
        ExtentReportManager.logInfo("validated the change your password page text");
        AppiumUtils.clickOnBackButton(getDriver());
        ExtentReportManager.logInfo("clicked on back arrow on change your password page");
        mySettingsPage.clickChangePassword();
        ExtentReportManager.logInfo("clicked on Change your password link");
        for (String[] data : MySettingsPageData.changeYourPasswordData) {
            String oldPasswordValue = data[0];
            String newPasswordValue = data[1];
            String confirmPasswordValue = data[2];
            String expectedErrorMessage = data[3];
            mySettingsPage.enterAndValidateChangeYourPasswordDetails(oldPasswordValue, newPasswordValue, confirmPasswordValue, expectedErrorMessage);
            ExtentReportManager.logInfo("Old Password is :" + oldPasswordValue + " and New Password :" + newPasswordValue + " and New Password :" + confirmPasswordValue + " and Error Messages : " + expectedErrorMessage);
        }

        mySettingsPage.clickEnterPasswordDetailsAndClickCrossIcon(password,password,password);
        ExtentReportManager.logInfo("enter the mandatory fields,click on cross icon and validate the error message");

        mySettingsPage.checkOldPasswordVisibilityToggleBehavior(password);
        ExtentReportManager.logInfo("click on visibility Toggle, Old password should visible to user");
        mySettingsPage.checkNewPasswordVisibilityToggleBehavior(password);
        ExtentReportManager.logInfo("click on visibility Toggle, New password should visible to user");
        mySettingsPage.checkConfirmPasswordVisibilityToggleBehavior(password);
        ExtentReportManager.logInfo("click on visibility Toggle, Confirm password should visible to user");
        String newPasswordValue = GenericUtils.generateRandomPassword();
        mySettingsPage.enterAndValidateChangeYourPasswordDetails(password, newPasswordValue, newPasswordValue);
        ExtentReportManager.logInfo("Generate random password and change the password");
        AppiumUtils.validatePageText(MySettingsPageData.DOWNLOAD_MY_INFORMATION_TXT);
        AppiumUtils.clickOnBackButton(getDriver());
        ExtentReportManager.logInfo("clicked on back arrow on My Settings page");
        accountPage.clickLogoutButton();
        ExtentReportManager.logInfo("clicked on log out button");
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");
        loginPage.enterCredentialsAndLogin(GenericUtils.getRegisteredEmailId(), GenericUtils.getRegisteredPassword());
        ExtentReportManager.logInfo("Login successful");
        homePage.clickAccountButton();
        loginPage.clickLogoutButton();
        ExtentReportManager.logInfo("click on log out button on home page");
    }

    @Test
    public void loginAsACandidateAndDownloadMyInformationValidation()  {
        homePage.clickLoginLink();
        ExtentReportManager.logInfo("clicked on Login link");
        loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(),ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Logged In ");
        homePage.clickAccountButton();
        ExtentReportManager.logInfo("clicked on Profile button");
        accountPage.clickOnMySettings();
        ExtentReportManager.logInfo("clicked on My Settings link");
        mySettingsPage.clickDownloadMyInformation();
        ExtentReportManager.logInfo("clicked on download my information link");
        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on Close Icon");
        AppiumUtils.validatePageText(MySettingsPageData.YOUR_PROFILE_VISIBILITY_TXT,
                MySettingsPageData.CHANGE_YOUR_PASSWORD_TXT,MySettingsPageData.MANAGE_EMAIL_PREFERENCES_TXT,
                MySettingsPageData.DOWNLOAD_MY_INFORMATION_TXT,MySettingsPageData.DELETE_MY_ACCOUNT_TXT,MySettingsPageData.YOUR_PROFILE_VISIBILITY_DESCRIPTION);
        ExtentReportManager.logInfo("validated the Settings page text");
        mySettingsPage.clickDownloadMyInformation();
        ExtentReportManager.logInfo("clicked on download my information link");
        AppiumUtils.validatePageText(MySettingsPageData.DOWNLOAD_MY_INFORMATION_TXT,MySettingsPageData.DOWNLOAD_MY_INFORMATION_DESCRIPTION);
        mySettingsPage.clickRequestMyData();
        ExtentReportManager.logInfo("clicked on Request My Data link");
        AppiumUtils.validatePageText(MySettingsPageData.DOWNLOAD_REQUEST_IN_PROGRESS,MySettingsPageData.DOWNLOAD_REQUEST_IN_PROGRESS_DESCRIPTION);
        ExtentReportManager.logInfo("validated the Download Request in progress text");
        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on Close Icon");
        AppiumUtils.validatePageText(MySettingsPageData.YOUR_PROFILE_VISIBILITY_TXT,
                MySettingsPageData.CHANGE_YOUR_PASSWORD_TXT,MySettingsPageData.MANAGE_EMAIL_PREFERENCES_TXT,
                MySettingsPageData.DOWNLOAD_MY_INFORMATION_TXT,MySettingsPageData.DELETE_MY_ACCOUNT_TXT,MySettingsPageData.YOUR_PROFILE_VISIBILITY_DESCRIPTION);
        ExtentReportManager.logInfo("validated the Settings page text");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            // Log the failure details with test name, error message, and stack trace
            logger.error("Test Failed: " + result.getName());
            logger.error("Failure Reason: " + result.getThrowable().getMessage());
            logger.error("Stack Trace: ", result.getThrowable());

            // Capture a screenshot to make it easier to debug the issue
            AppiumUtils.captureScreenshot(getDriver(), result.getName());

            // Add failure details to the test report
            Reporter.log("Test Failed: " + result.getName());
            Reporter.log("Failure Reason: " + result.getThrowable().getMessage());
            Reporter.log("Stack Trace: ");
            Reporter.log(getStackTrace(result.getThrowable()));
        } else {
            // Log the successful test completion
            logger.info("Test Passed: " + result.getName());
        }
    }
}

