package com.cvl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.DeleteMyAccountPageData;
import com.rl.testData.MyProfilePageData;
import com.rl.testData.MySettingsPageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.tests.android.JobSearchTest;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import com.rl.utils.GenericUtils;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import java.io.IOException;

import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;

public class DeleteMyAccountTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(JobSearchTest.class);
    private HomePage homePage;
    private CommonPage commonPage;
    private WebElement frameLayout;
    private AccountPage accountPage;
    private LoginPage loginPage;
    private RegisterCandidatePage registerCandidatePage;
    private DeleteMyAccountPage deleteMyAccountPage;
    private static boolean isFirstTest = true;

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        accountPage = new AccountPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        deleteMyAccountPage = new DeleteMyAccountPage(getDriver());
        commonPage = new CommonPage(getDriver());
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
    public void validateDeleteMyAccountCancelRequest(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("Clicking on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate");
        ExtentReportManager.logInfo("Clicking on Profile button");
        accountPage.clickDeleteMyAccount();
        ExtentReportManager.logInfo("Clicking on Delete My Account");
        AppiumUtils.validatePageText(DeleteMyAccountPageData.DELETE_MY_ACCOUNT_TXT,DeleteMyAccountPageData.RESUME_AND_ACCOUNT_HISTORY_TXT,
                DeleteMyAccountPageData.YOUR_ACCOUNT_IS_DELETED_TXT,DeleteMyAccountPageData.DELETING_YOUR_ACCOUNT_WARNING_TXT,
                DeleteMyAccountPageData.I_WANT_TO_DELETE_MY_ACCOUNT_TXT,DeleteMyAccountPageData.KEEP_MY_ACCOUNT_TXT,
                DeleteMyAccountPageData.ACCOUNT_HISTORY_IS_DELETED_TXT,DeleteMyAccountPageData.EMAIL_NOTIFICATIONS_TXT,
                DeleteMyAccountPageData.SAVED_YOUR_DETAILS_TXT);
        ExtentReportManager.logInfo("Validate the Delete My Account page text");
        deleteMyAccountPage.clickIWantToDeleteMyAccount();
        ExtentReportManager.logInfo("Clicking on I want to delete my account link");
        deleteMyAccountPage.clickCancelButton();
        ExtentReportManager.logInfo("Clicking on cancel button");
        AppiumUtils.validatePageText(DeleteMyAccountPageData.DELETE_MY_ACCOUNT_TXT);
        commonPage.clickOnIconButton();
        ExtentReportManager.logInfo("Click on Back Button");
        accountPage.verifyAccountPageSectionsAsaLoggedInUser();
        ExtentReportManager.logInfo("Verify My Profile,My Settings,Log out and Delete Account sections are displayed");
    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void validateDeleteMyAccountAndVerifyDeletedAccount(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws InterruptedException, IOException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("Clicking on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate");
        ExtentReportManager.logInfo("Clicking on Profile button");
        accountPage.clickDeleteMyAccount();
        ExtentReportManager.logInfo("Clicking on Delete My Account");
        AppiumUtils.validatePageText(DeleteMyAccountPageData.DELETE_MY_ACCOUNT_TXT);
        deleteMyAccountPage.clickIWantToDeleteMyAccount();
        ExtentReportManager.logInfo("Clicking on I want to delete my account link");
        AppiumUtils.validatePageText(DeleteMyAccountPageData.DELETE_ACCOUNT_TXT,DeleteMyAccountPageData.DELETE_ACCOUNT_POP_UP_TXT);
        deleteMyAccountPage.clickDeleteButton();
        ExtentReportManager.logInfo("Clicking on Delete Button");
        homePage.clickLoginLink();
        ExtentReportManager.logInfo("Clicking on login link");
        loginPage.enterCredentialsAndLogin(GenericUtils.getRegisteredEmailId(), ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Log-in with Deleted account credentials");
        AppiumUtils.validatePageText("Incorrect email or password. Please try again.");
        ExtentReportManager.logInfo("validating the error message");
    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void validateKeepMyAccountRequest(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("Clicking on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate");
        ExtentReportManager.logInfo("Clicking on Profile button");
        accountPage.clickDeleteMyAccount();
        ExtentReportManager.logInfo("Clicking on Delete My Account");
        AppiumUtils.validatePageText(DeleteMyAccountPageData.DELETE_MY_ACCOUNT_TXT);
        deleteMyAccountPage.clickKeepMyAccount();
        ExtentReportManager.logInfo("Clicking on Keep my account link");
        accountPage.verifyAccountPageSectionsAsaLoggedInUser();
        ExtentReportManager.logInfo("Verify My Profile,My Settings,Log out and Delete Account sections are displayed");
    }

    @Test
    public void verifyProfileAndSettingsSectionAsALoggedOutUser() {
        ExtentReportManager.logInfo("Clicked on Profile Button");
        accountPage.verifyAccountPageSectionsAsaLoggedOutUser();
        ExtentReportManager.logInfo("Verify My Profile and My Settings sections are displayed");
        accountPage.clickOnMyProfile();
        ExtentReportManager.logInfo("Clicked on My Profile section");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("Verify My Profile Text");
        commonPage.clickOnBackButton();
        ExtentReportManager.logInfo("Click on Back Button");
        accountPage.clickOnMySettings();
        ExtentReportManager.logInfo("Clicked on My Settings section");
        AppiumUtils.validatePageText(MySettingsPageData.MY_SETTINGS_TXT);
        ExtentReportManager.logInfo("Verify My Profile Text");
        commonPage.clickOnIconButton();
        ExtentReportManager.logInfo("Click on Back Button");
        accountPage.verifyAccountPageSectionsAsaLoggedOutUser();
        ExtentReportManager.logInfo("Verify My Profile and My Settings sections are displayed");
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

