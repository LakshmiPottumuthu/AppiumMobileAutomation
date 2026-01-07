package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.CommonPageData;
import com.rl.testData.LoginPageData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

import java.io.IOException;

import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;


public class LoginTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private CommonPage commonPage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;
    private RegisterCandidatePage registerCandidatePage;

    String password = ConfigLoader.getPassword();

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        commonPage = new CommonPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        // Skip launching the app for the first test method
        if (isFirstTest) {
            isFirstTest = false;  // Set to false after the first test, skipping app launch
        } else {
            // For subsequent tests, launch the app
            AppiumUtils.restartAppWithClearedData(getDriver());
            AppiumUtils.startAppActivity(getDriver());
        }
        AppiumUtils.initializeWait(getDriver());
        //frameLayout = AppiumUtils.getContentFrame();
        //AppiumUtils.verifyFrameLayout(frameLayout);
        commonPage.clickRemindMeLaterLink();
    }

    @Test
    public void loginWithValidCredentials() {
        homePage.clickLoginLink();
        ExtentReportManager.logInfo("Click on Login button on home page");

        loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(), ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Login successful");
        homePage.clickAccountButton();
        loginPage.clickLogoutButton();
        ExtentReportManager.logInfo("click on log out button on home page");
    }

    @Test
    public void loginWithInvalidUsernameAndPassword() {
        homePage.clickLoginLink();

        for (String[] data : LoginPageData.loginData) {
            String emailValue = data[0];
            String passwordValue = data[1];
            String expectedEmailErrorMessage = data[2];
            String expectedPasswordErrorMessage = data[3];
            loginPage.enterAndValidateLoginDetails(emailValue, passwordValue, expectedEmailErrorMessage, expectedPasswordErrorMessage);
            ExtentReportManager.logInfo("Email Id :" + emailValue + " and Password :" + passwordValue + " and Error Messages : " + expectedEmailErrorMessage + "," + expectedPasswordErrorMessage);
        }
        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on back link and Home screen is visible to user");
    }

    @Test
    public void validateCrossIconAndPasswordToggleBehavior() throws InterruptedException {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");

        loginPage.clickEnterCredentialsAndClickCrossIcon(ConfigLoader.getEmailId(), password);
        ExtentReportManager.logInfo("Enter Credentials and click on cross icon for each field");
        AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        ExtentReportManager.logInfo("click on log out button on home page");

        loginPage.enterPassword(password);
        ExtentReportManager.logInfo(String.format("Entered the Password: %s", password));

        registerCandidatePage.validatePasswordNotVisibile(password);
        ExtentReportManager.logInfo("Password is not visible to the user initially");

        registerCandidatePage.clickOnPasswordVisibilityToggle();
        ExtentReportManager.logInfo("Clicked on password visibility toggle");

        registerCandidatePage.validatePasswordIsVisible(password);
        ExtentReportManager.logInfo("Password is visible to the user after toggle");
    }

    @Test
    public void forgottenPasswordAndBacklinksFunctionality() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("clicked login link on Home page");
        loginPage.clickBackLink();
        ExtentReportManager.logInfo("clicked on Back link on login page");

        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("clicked login link on Home page");
        AppiumUtils.waitAndClick(LoginPageData.FORGOTTEN_YOUR_PASSWORD_LNK);
        ExtentReportManager.logInfo("clicked on forgot password link on login page");
        AppiumUtils.waitAndClick(LoginPageData.CHANGE_YOUR_MIND_LNK);
        ExtentReportManager.logInfo("clicked on change your mind? Back to login link on Reset your password page");

        AppiumUtils.waitAndClick(LoginPageData.FORGOTTEN_YOUR_PASSWORD_LNK);
        ExtentReportManager.logInfo("clicked on forgot password link on login page");
        AppiumUtils.validatePageText(LoginPageData.CONFIRM_YOUR_EMAIL, LoginPageData.RESET_YOUR_PASSWORD_PAGE_TXT);
        ExtentReportManager.logInfo("validating Text:" + LoginPageData.CONFIRM_YOUR_EMAIL + " and " + LoginPageData.RESET_YOUR_PASSWORD_PAGE_TXT);

        loginPage.enterEmailAddress("bob");
        loginPage.clickSubmitButton();
        ExtentReportManager.logInfo("Entered user name and clicked on submit button");
        AppiumUtils.validatePageText(LoginPageData.ENTER_VALID_EMAIL_ADDRESS_TXT);
        ExtentReportManager.logInfo("validating Text:" + LoginPageData.ENTER_VALID_EMAIL_ADDRESS_TXT);
        loginPage.enterEmailAddress("bob@gmail.com");
        loginPage.clickSubmitButton();
        AppiumUtils.validatePageText(LoginPageData.RESET_YOUR_PASSWORD_TXT, LoginPageData.CHECK_YOUR_EMAIL_TXT, LoginPageData.PASSWORD_RESET_LNK_TXT);
        loginPage.clickBackToLogin();
        ExtentReportManager.logInfo("clicked on Back to login link");

        AppiumUtils.waitAndClick(LoginPageData.CANDIDATE_LOGIN_TEXT);
        ExtentReportManager.logInfo("validated login page text");
        AppiumUtils.waitAndClick(LoginPageData.FORGOTTEN_YOUR_PASSWORD_LNK);
        ExtentReportManager.logInfo("clicked on forgot password link on login page");

    }

    @Test
    public void validationOfCloseIconLinkOnForgotPasswordPage() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        AppiumUtils.waitAndClick(LoginPageData.FORGOTTEN_YOUR_PASSWORD_LNK);
        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on cross button and Home screen is visible to user");

        AppiumUtils.waitAndClick(LoginPageData.CANDIDATE_LOGIN_TEXT);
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

