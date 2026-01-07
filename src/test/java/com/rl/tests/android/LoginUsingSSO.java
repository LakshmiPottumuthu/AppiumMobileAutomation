package com.rl.tests.android;

import com.aventstack.extentreports.model.Log;
import com.rl.pages.android.*;
import com.rl.testData.CommonPageData;
import com.rl.testData.JobSearchProcessData;
import com.rl.base.BaseTest;
import com.rl.testData.LoginPageData;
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


public class LoginUsingSSO extends BaseTest{
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private CommonPage commonPage;
    private JobSearchPage jobSearchPage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;
    private RegisterCandidatePage registerCandidatePage;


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
        frameLayout = AppiumUtils.getContentFrame();
        AppiumUtils.verifyFrameLayout(frameLayout);
        commonPage.clickRemindMeLaterLink();
    }

    @Test
    public void loginACandidateWithGoogleSSO() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");
        AppiumUtils.validatePageText(LoginPageData.CONTINUE_WITH_GOOGLE);
        ExtentReportManager.logInfo("validated google SSO button");
        loginPage.clickGoogleSSOButton();
        ExtentReportManager.logInfo("clicked google SSO button");
        //loginPage.enterEmailForSSO(GenericUtils.generateRandomEmail());
        registerCandidatePage.clickOnNextButton();
        AppiumUtils.validatePageText(LoginPageData.VERIFY_ITS_YOU);
    }

    @Test
    public void loginAndApplyWithGoogleSSO() throws InterruptedException {
        homePage.performSearchWithFilters("", "");
        AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
        ExtentReportManager.logInfo("Job search with keyword and without location");
        jobSearchPage.enterKeyword(JobSearchProcessData.SALES);
        AppiumUtils.validatePageText(JobSearchProcessData.SALES + " jobs");
        jobSearchPage.clickOnJobCardTitleAndApplyNow(JobSearchProcessData.SALES);
        AppiumUtils.validatePageText(LoginPageData.CONTINUE_WITH_GOOGLE);
        ExtentReportManager.logInfo("validated google SSO button");
        loginPage.clickGoogleSSOButton();
        ExtentReportManager.logInfo("clicked google SSO button");
        //loginPage.enterEmailForSSO(GenericUtils.generateRandomEmail());
        registerCandidatePage.clickOnNextButton();
        AppiumUtils.validatePageText(LoginPageData.VERIFY_ITS_YOU);
    }

    @Test
    public void forgotEmailOnGoogleSSO() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");
        AppiumUtils.validatePageText(LoginPageData.CONTINUE_WITH_GOOGLE);
        ExtentReportManager.logInfo("validated google SSO button");
        loginPage.clickGoogleSSOButton();
        ExtentReportManager.logInfo("clicked google SSO button");
        AppiumUtils.validatePageText(LoginPageData.SIGN_IN);
        registerCandidatePage.clickOnNextButton();
        AppiumUtils.validatePageText(LoginPageData.ENTER_AN_EMAIL_OR_PHONE_NUMBER,LoginPageData.CREATE_ACCOUNT,LoginPageData.FORGOT_EMAIL);
        loginPage.enterEmailForSSO(GenericUtils.getRegisteredEmailId());
        registerCandidatePage.clickOnNextButton();
        AppiumUtils.validatePageText(LoginPageData.FIND_YOUR_EMAIL,LoginPageData.ENTER_RECOVERY_EMAIL_PHONE_NUMBER);
    }

    @Test
    public void logoutUsingGoogleSSO() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");

        loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(), ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Login successful");
        homePage.clickAccountButton();
        loginPage.clickLogoutButton();
        ExtentReportManager.logInfo("click on log out button on home page");
        AppiumUtils.validatePageText("Upload your Resume");
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");
        AppiumUtils.validatePageText(LoginPageData.CONTINUE_WITH_GOOGLE);
        ExtentReportManager.logInfo("validated google SSO button");
        loginPage.clickGoogleSSOButton();
        ExtentReportManager.logInfo("clicked google SSO button");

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

