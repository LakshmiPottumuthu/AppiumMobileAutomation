package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.*;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import java.io.IOException;

import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;

public class JobAlertsTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private RegisterCandidatePage registerCandidatePage;
    private CommonPage commonPage;
    private JobAlertsPage jobAlertsPage;
    private JobSearchPage jobSearchPage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        commonPage = new CommonPage(getDriver());
        jobAlertsPage = new JobAlertsPage(getDriver());
        jobSearchPage = new JobSearchPage(getDriver());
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
    public void accessAndVerifyJobAlertsPageAsLoggedOutUser() {
        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        AppiumUtils.validatePageText(JobAlertsPageData.JOB_ALERTS_TXT,JobAlertsPageData.DONT_MISS_YOUR_NEXT_OPPORTUNITY_TXT,
                JobAlertsPageData.LOGIN_OR_CREATE_ACCOUNT_TXT,CommonPageData.LOGIN_LNK,CommonPageData.REGISTER_AN_ACCOUNT_LNK);
        ExtentReportManager.logInfo("Validated the Job Alerts Page Text as a logged out user");
        AppiumUtils.waitAndClick(CommonPageData.REGISTER_AN_ACCOUNT_LNK);
        ExtentReportManager.logInfo("clicked on Register an Account link");
        AppiumUtils.validatePageText(RegistrationProcessData.REGISTER_PAGE_TITLE, RegistrationProcessData.ALREADY_HAVE_AN_ACCOUNT_TEXT,
                RegistrationProcessData.MINIMUM_6_CHARACTERS_TEXT, RegistrationProcessData.TERMS_CONDITION_TEXT);
        ExtentReportManager.logInfo("Candidate should land on Registration Page and validating the Registration page text");
        registerCandidatePage.clickOnBackButton();
        ExtentReportManager.logInfo("clicked on back button");
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("clicked on Login link");
        AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        ExtentReportManager.logInfo("Candidate should land on Login Page and validating the Login page text");
    }
    @Test (dataProvider = "personalDetailsData", dataProviderClass = MyProfilePageData.class)
    public void verifyJobAlertForRegisteredCandidateAndValidationWithExistingJobAlert(String firstName,String lastName,String zipCode,String contactNumber,
                                                                      String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a candidate");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        /*Once PROD-17810 defect is fixed remove the alert creation code line no: 84-91 */
        Thread.sleep(1000);
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.clickOnNo();
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        //PROD-17810 - once fixed enable below line 93 and remove line 94
        //AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,jobTitle);
        Thread.sleep(1000);
        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
        jobAlertsPage.validateAlertActivationStatus(true);
        ExtentReportManager.logInfo("Validated Created alert is Activated");
        //PROD-17810 - once fixed enable below line 99 and remove line 100
        //jobAlertsPage.validateRegisteredCandidateLocation(zipCode);
        jobAlertsPage.validateRegisteredCandidateLocation(JobAlertsPageData.LOCATION);
        //PROD-17810 - once fixed enable below code 103-104
//        jobAlertsPage.validateRegisteredCandidateSalMinMax(salary);
//        ExtentReportManager.logInfo("Validated Created alert Max and Min Salary value");
        // Creating the Same alert again

        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
       //; jobAlertsPage.enterKeyword(jobTitle);
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        jobAlertsPage.validateAlertAlreadyExistsText(JobAlertsPageData.ALERTS_ALREADY_EXISTS_TXT,JobAlertsPageData.ALERTS_ALREADY_EXISTS_MESSAGE_TXT);
        ExtentReportManager.logInfo("Validated the Job Alert already exists message");
        jobAlertsPage.clickOnOKButton();

        jobAlertsPage.selectDistanceFromList(JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected distance drop down value"+JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMinimumFromList(JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected Salary Min drop down value"+JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMaximumFromList(JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected Salary Max drop down value"+JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        //PROD-17810 - once fixed enable below line 93 and remove line 94
        //AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,jobTitle);
        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
        jobAlertsPage.validateAlertActivationStatus(true);
        ExtentReportManager.logInfo("Validated Created alert is Activated");
        jobAlertsPage.validateSalMinMax(JobAlertsPageData.SALMIN_DROPDOWN_VALUE,JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Validated Created alert min Salary is : "+JobAlertsPageData.SALMIN_DROPDOWN_VALUE + "and Max Salary is :"+ JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobAlertsPage.validateLocation(JobAlertsPageData.LOCATION,JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Validated Created alert Location is : "+ JobAlertsPageData.LOCATION);

    }
    @Test (dataProvider = "personalDetailsData", dataProviderClass = MyProfilePageData.class)
    public void deactivateJobAlertCancelJobAlertDeletionAndDeleteJobAlertForRegisteredCandidate(String firstName,String lastName,String zipCode,String contactNumber,
                                                                                      String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a candidate");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        Thread.sleep(1000);
        /*Once PROD-17810 defect is fixed remove the alert creation code line no: 148-157 */
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.clickOnNo();
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        Thread.sleep(1000);

        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
        jobAlertsPage.validateAlertActivationStatus(true);
        ExtentReportManager.logInfo("Created Job alert is activated");
        //Deactivate job alert
        jobAlertsPage.clickOnAlertToggle();
        ExtentReportManager.logInfo("clicked on deactivate toggle");
        jobAlertsPage.validateAlertActivationStatus(false);
        ExtentReportManager.logInfo("Created Job alert is deactivated");

        //cancel job alert deletion
        jobAlertsPage.clickOnDeleteIcon();
        ExtentReportManager.logInfo("clicked on Delete Icon");
        jobAlertsPage.validateDeleteAlertPopUpText(JobAlertsPageData.DELETE_THIS_ALERT_TXT,JobAlertsPageData.DELETE_ALERT_MESSAGE_TXT);
        jobAlertsPage.clickOnCancel();
        ExtentReportManager.logInfo("clicked on Cancel Button");
        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);

        //delete job alert
        jobAlertsPage.clickOnDeleteIcon();
        ExtentReportManager.logInfo("click on Delete Icon");
        jobAlertsPage.clickOnDeleteAlert();
        ExtentReportManager.logInfo("Created Delete Alert Button");
        AppiumUtils.validatePageText(JobAlertsPageData.NO_JOB_ALERT_TXT,JobAlertsPageData.NO_JOB_ALERT_MESSAGE_TXT);

        //Creating Deleted job Alert
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        Thread.sleep(1000);
        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
    }

    @Test (dataProvider = "personalDetailsData", dataProviderClass = MyProfilePageData.class)
    public void editJobAlertForRegisteredCandidate(String firstName,String lastName,String zipCode,String contactNumber,
                                                                                                String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a candidate");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        Thread.sleep(1000);
        /*Once PROD-17810 defect is fixed remove the alert creation code line no: 212-220 */
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.clickOnNo();
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        Thread.sleep(1000);

        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
        jobAlertsPage.validateAlertActivationStatus(true);
        ExtentReportManager.logInfo("Created Job alert is activated");

        //Edit Alert
        jobAlertsPage.clickOnEditIcon();
        jobAlertsPage.clickOnKeywordFieldAndClickCrossIcon();
        ExtentReportManager.logInfo("Clicked on Keywords Field and Clicked on cross icon");
        jobAlertsPage.clickOnLocationFieldAndClickCrossIcon();
        ExtentReportManager.logInfo("Clicked on Location Field and Clicked on cross icon");
        AppiumUtils.validatePageText(JobAlertsPageData.KEYWORDS_ERROR_MESSAGE_TXT,JobAlertsPageData.LOCATION_ERROR_MESSAGE_TXT);

        //Invalid Keyword and Location
//        jobAlertsPage.enterKeyword(JobAlertsPageData.INVALID_KEYWORD);
//        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.INVALID_KEYWORD);
//        jobAlertsPage.enterLocation(JobAlertsPageData.INVALID_LOCATION);
//        ExtentReportManager.logInfo("Entered Location : "+JobAlertsPageData.INVALID_LOCATION);
//        jobAlertsPage.clickOnSaveChanges();
//        ExtentReportManager.logInfo("Clicked on Save Changes button");
//        AppiumUtils.validatePageText(JobAlertsPageData.KEYWORDS_SPECIAL_CHARACTERS_TXT,JobAlertsPageData.PLEASE_ENTER_A_VALID_LOCATION_TXT);

        jobAlertsPage.enterKeyword(JobAlertsPageData.UPDATED_KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.UPDATED_KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.UPDATED_LOCATION);
        ExtentReportManager.logInfo("Entered Location : "+JobAlertsPageData.UPDATED_LOCATION);
        jobAlertsPage.selectDistanceFromList(JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected Distance : "+JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMinimumFromList(JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected Salary Minimum : "+JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMaximumFromList(JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Selected Salary Maximum : "+JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobAlertsPage.clickOnSaveChanges();
        ExtentReportManager.logInfo("Clicked on Save Changes button");
        AppiumUtils.validatePageText(JobAlertsPageData.ALERTS_CREATED_TXT,JobAlertsPageData.UPDATED_KEYWORD);
        ExtentReportManager.logInfo("Alert is Created and validated the alert");
//        jobAlertsPage.validateAlertActivationStatus(true);
//        ExtentReportManager.logInfo("Validated Created alert is Activated");
        jobAlertsPage.validateSalMinMax(JobAlertsPageData.SALMIN_DROPDOWN_VALUE,JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Validated Created alert min Salary is : "+JobAlertsPageData.SALMIN_DROPDOWN_VALUE + "and Max Salary is :"+ JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobAlertsPage.validateLocation(JobAlertsPageData.UPDATED_LOCATION,JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        ExtentReportManager.logInfo("Validated Created alert Location is : "+ JobAlertsPageData.UPDATED_LOCATION);

    }


    @Test
    public void validateCreateAJobAlertPageFieldsAsAExistingCandidate() throws InterruptedException {

        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");

        loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(), ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Login successful");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        AppiumUtils.validatePageText(JobAlertsPageData.CREATE_A_NEW_ALERT_TXT,JobAlertsPageData.STAY_UPDATED_TXT);
        ExtentReportManager.logInfo("Validated the Job Alerts Page Text as a logged In user");
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.clickOnNo();
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        AppiumUtils.validatePageText(JobAlertsPageData.KEYWORDS_ERROR_MESSAGE_TXT,JobAlertsPageData.LOCATION_ERROR_MESSAGE_TXT);
        ExtentReportManager.logInfo("Validated the Keywords and Location Error messages");
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        ExtentReportManager.logInfo("Entered Location : "+JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnKeywordFieldCrossIconAndValidateText();
        ExtentReportManager.logInfo("Cleared the Keyword Field Text and Validated the Field should be Empty");
        jobAlertsPage.clickOnLocationFieldCrossIconAndValidateText();
        ExtentReportManager.logInfo("Cleared the Location Field Text and Validated the Field should be Empty");
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");
        AppiumUtils.validatePageText(JobAlertsPageData.KEYWORDS_ERROR_MESSAGE_TXT,JobAlertsPageData.LOCATION_ERROR_MESSAGE_TXT);
        ExtentReportManager.logInfo("Validated the Keywords and Location Error messages");
        commonPage.clickOnBackButton();
        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        ExtentReportManager.logInfo("Entered Location : "+JobAlertsPageData.LOCATION);
        for (String[] data : JobAlertsPageData.distanceDropDownValues) {
            jobAlertsPage.verifyDistanceDropDownValues(data);
            String values = String.join(", ", data);
            ExtentReportManager.logInfo("Distance Dropdown Values: " + values);
        }
        for (String[] data : JobAlertsPageData.salMinDropDownValues) {
            jobAlertsPage.verifySalMinDropDownValues(data);
            String values = String.join(", ", data);
            ExtentReportManager.logInfo("Salary Minimum Dropdown Values: " + values);
        }
        for (String[] data : JobAlertsPageData.salMaxDropDownValues) {
            jobAlertsPage.verifySalMaxDropDownValues(data);
            String values = String.join(", ", data);
            ExtentReportManager.logInfo("Salary Maximum Dropdown Values: " + values);
       }
        jobAlertsPage.selectDistanceFromList(JobAlertsPageData.DISTANCE_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMinimumFromList(JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        jobAlertsPage.assertSalaryMaxGreaterThanMin(JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        jobAlertsPage.selectSalaryMinimumFromList(JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobAlertsPage.assertSalaryMaxAsAny(JobAlertsPageData.SALMAX_ANY_DROPDOWN_VALUE);
    }

    @Test(dataProvider = "personalDetailsData", dataProviderClass = MyProfilePageData.class)
    public void validateSearchJobAlertAsARegisteredCandidate (String firstName, String lastName, String zipCode, String contactNumber, String jobTitle, String salary,int jobType) throws IOException, InterruptedException{
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a candidate");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        Thread.sleep(1000);

        jobAlertsPage.clickOnCreateAJobAlert();
        ExtentReportManager.logInfo("Clicked on Create A Job Alert button");
        jobAlertsPage.clickOnNo();
        jobAlertsPage.enterKeyword(JobAlertsPageData.KEYWORD);
        ExtentReportManager.logInfo("Entered Keyword : "+JobAlertsPageData.KEYWORD);
        jobAlertsPage.enterLocation(JobAlertsPageData.LOCATION);
        jobAlertsPage.clickOnCreateAlert();
        ExtentReportManager.logInfo("Clicked on Create Alert button");

        AppiumUtils.waitAndClick(JobAlertsPageData.ALERTS_TXT);
        ExtentReportManager.logInfo("clicked on Alerts link");
        AppiumUtils.validatePageText(JobAlertsPageData.CREATE_A_NEW_ALERT_TXT, JobAlertsPageData.STAY_UPDATED_TXT);
        ExtentReportManager.logInfo("Validated the Job Alerts Page Text as a logged In user");
        jobAlertsPage.clickSearchIcon();
        ExtentReportManager.logInfo("Clicked on search icon on existing job alert");
        jobSearchPage.assertJobSearchPageInputs(JobAlertsPageData.KEYWORD, JobAlertsPageData.LOCATION);
        ExtentReportManager.logInfo("validate job search page keyword and location prefilled");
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