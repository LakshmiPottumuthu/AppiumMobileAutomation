package com.rl.tests.android;


import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.*;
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

public class MyJobsTest extends BaseTest {
        private static final Logger logger = Logger.getLogger(JobSearchTest.class);
        private JobSearchPage jobSearchPage;
        private HomePage homePage;
        private CommonPage commonPage;
        private RegisterCandidatePage registerCandidatePage;
        private LoginPage loginPage;
        private MyJobsPage myJobsPage;
        private WebElement frameLayout;
        private boolean isFirstTest = true;

        @BeforeMethod
        public void setUpTest() throws IOException, InterruptedException {
            jobSearchPage = new JobSearchPage(getDriver());
            homePage = new HomePage(getDriver());
            loginPage = new LoginPage(getDriver());
            registerCandidatePage = new RegisterCandidatePage(getDriver());
            myJobsPage = new MyJobsPage(getDriver());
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

        @Test
        public void verifySavedJobsOnJobCardAsALoggedOutCandidate() {
            homePage.clickMyJobsButton();
            ExtentReportManager.logInfo("click on my jobs button");
            AppiumUtils.validatePageText(MyJobsPageData.MY_JOBS_TXT, CommonPageData.LOGIN_LNK, CommonPageData.REGISTER_AN_ACCOUNT_LNK);
            ExtentReportManager.logInfo("Validated my jobs texts");
            AppiumUtils.waitAndClick(CommonPageData.REGISTER_AN_ACCOUNT_LNK);
            ExtentReportManager.logInfo("click on register an account link");
            AppiumUtils.validatePageText(RegistrationProcessData.REGISTER_PAGE_TITLE);
            registerCandidatePage.clickOnBackButton();
            ExtentReportManager.logInfo("clicked on back button");
            AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
            ExtentReportManager.logInfo("My jobs screen is visible to user");
            homePage.clickHomeButton();
            homePage.clickFindJobs();
            ExtentReportManager.logInfo("click on find jobs button");
            jobSearchPage.clickSavedJobIcon();
            AppiumUtils.validatePageText(JobSearchProcessData.LOGIN_OR_REGISTER_TO_SAVE,JobSearchProcessData.CLOSE,JobSearchProcessData.LOGIN);
            ExtentReportManager.logInfo("Validated saved jobs error message");
            AppiumUtils.waitAndClick(JobSearchProcessData.CLOSE);
            AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
            AppiumUtils.waitAndClick(JobSearchProcessData.LOGIN);
            AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        }

        @Test
        public void verifySavedJobsOnJobCardAsALoggedInCandidate() {
            homePage.clickLoginLink();
            ExtentReportManager.logInfo("clicked on Login link");
            loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(),ConfigLoader.getPassword());
            ExtentReportManager.logInfo("Logged In ");
            homePage.clickFindJobs();
            ExtentReportManager.logInfo("click on find jobs button");
            jobSearchPage.clickSavedJobIcon();
            ExtentReportManager.logInfo("click saved job icon");
            homePage.clickMyJobsButton();
            ExtentReportManager.logInfo("click on my jobs button");
            AppiumUtils.validatePageText(MyJobsPageData.MY_SAVED_JOBS,MyJobsPageData.MY_APPLICATIONS);
            myJobsPage.validateSavedJob();
            ExtentReportManager.logInfo("validated saved job");

        }
        @Test
        public void verifySavedJobsOnJobViewAsALoggedOutCandidate() throws InterruptedException {
            homePage.clickFindJobs();
            ExtentReportManager.logInfo("click on find jobs button");
            jobSearchPage.clickSavedJobIcon();
            AppiumUtils.validatePageText(JobSearchProcessData.LOGIN_OR_REGISTER_TO_SAVE);
            myJobsPage.isCloseButtonVisibleFromPopUp();
            myJobsPage.isLoginButtonVisibleFromPopUp();
            ExtentReportManager.logInfo("Validated saved jobs error message");
            myJobsPage.clickCloseButton();
            jobSearchPage.clickSavedJobIcon();
            myJobsPage.clickLoginButton();
            AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        }

        @Test
        public void verifySavedJobsOnJobViewAsALoggedInCandidate() throws InterruptedException {
            homePage.clickLoginLink();
            ExtentReportManager.logInfo("clicked on Login link");
            loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(),ConfigLoader.getPassword());
            ExtentReportManager.logInfo("Logged In ");
            homePage.clickFindJobs();
            ExtentReportManager.logInfo("click on find jobs button");
            jobSearchPage.clickOnJobCardTitleAndApplyNow(JobSearchProcessData.SALES);
            jobSearchPage.clickSavedJobIcon();
            ExtentReportManager.logInfo("click saved job icon");
            homePage.clickMyJobsButton();
            ExtentReportManager.logInfo("click on my jobs button");
            AppiumUtils.validatePageText(MyJobsPageData.MY_SAVED_JOBS,MyJobsPageData.MY_APPLICATIONS);
            myJobsPage.validateSavedJob();
            ExtentReportManager.logInfo("validated saved job");
        }
        @Test(dataProvider = "successfullRegistrationData", dataProviderClass = RegistrationProcessData.class)
        public void verifyAccessMyApplications(String firstName,String lastName,String zipCode,String contactNumber,
                                               String jobTitle,String salary,int jobType,
                                               String availability,String willingToTravel,
                                               String willingToRelocate,String driversLicense) throws InterruptedException, IOException {
            homePage.clickRegisterNow();
            ExtentReportManager.logInfo("click on register button");
            registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(),ConfigLoader.getPassword());
            ExtentReportManager.logInfo("enter email and password to register a candidate");
            registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
            ExtentReportManager.logInfo("Resume uploaded successfully");
            registerCandidatePage.clickOnNextButton();
            ExtentReportManager.logInfo("click next button");

            registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);
            ExtentReportManager.logInfo("Enter page 3 details");
            registerCandidatePage.clickOnCompleteYourProfile();
            ExtentReportManager.logInfo("click on Complete profile");

            homePage.clickFindJobs();
            ExtentReportManager.logInfo("click on find jobs button");
            jobSearchPage.clickOnJobCardTitleAndApplyNow(JobSearchProcessData.NON_EXTERNAL_TEST_JOB);
            ExtentReportManager.logInfo("click on job title and apply now");
            AppiumUtils.waitAndClick(JobSearchProcessData.CONTINUE);
            ExtentReportManager.logInfo("click on continue button");
            AppiumUtils.validatePageText(JobApplyPageData.JOB_SUCCESSFUL_APPLY_TXT);
            ExtentReportManager.logInfo("validate job applied message");
            AppiumUtils.waitAndClick(JobApplyPageData.BACK_TO_SEARCH_RESULTS);
            ExtentReportManager.logInfo("click on back to search results");
            homePage.clickMyJobsButton();
            ExtentReportManager.logInfo("click my jobs button");
            AppiumUtils.waitAndClick(MyJobsPageData.MY_APPLICATIONS);
            ExtentReportManager.logInfo("click on my application button");
            myJobsPage.isApplicationToolTipVisible();
            ExtentReportManager.logInfo("is application tool tip visible");
            myJobsPage.verifyAppliedJob();
            ExtentReportManager.logInfo("verify applied job");
            myJobsPage.clickOnJobTitle();
            ExtentReportManager.logInfo("click on job title");
            myJobsPage.validateJobViewPage();
            ExtentReportManager.logInfo("validate job view page");
            myJobsPage.clickJobViewPageCloseIcon();
            ExtentReportManager.logInfo("click on close icon on job view page");
            myJobsPage.clickOnJobTitle();
            ExtentReportManager.logInfo("click on job title");
            myJobsPage.clickSavedJobIconOnJobViewPage();
            ExtentReportManager.logInfo("click on save job icon on job view page");
            myJobsPage.clickJobViewPageCloseIcon();
            ExtentReportManager.logInfo("click om close icon on job view page");
            AppiumUtils.waitAndClick(MyJobsPageData.MY_SAVED_JOBS);
            ExtentReportManager.logInfo("click on my saved jobs button");
            myJobsPage.validateSavedJob();
            ExtentReportManager.logInfo("verify saved job");
            myJobsPage.clickOnJobTitle();
            ExtentReportManager.logInfo("click on job title");
            myJobsPage.validateJobViewPage();
            ExtentReportManager.logInfo("validate job view page");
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
