package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.CommonPageData;
import com.rl.testData.MyProfilePageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.*;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import java.io.IOException;
import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;


public class MyProfileTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private AccountPage accountPage;
    private RegisterCandidatePage registerCandidatePage;
    private CommonPage commonPage;
    private MyProfilePage myProfilePage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        accountPage = new AccountPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        myProfilePage = new MyProfilePage(getDriver());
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
    @Test (dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerAsACandidateAndValidateReplaceResumeMessages(String firstName,String lastName,String zipCode,String contactNumber,
                                                                       String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate with Email Id : "+GenericUtils.getRegisteredEmailId());
        homePage.clickAccountButton();
        ExtentReportManager.logInfo("clicked on Account button");
        accountPage.clickOnMyProfile();
        ExtentReportManager.logInfo("clicked on My Profile link");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("validated the Profile page text");
        myProfilePage.clickReplaceResume();
        ExtentReportManager.logInfo("clicked on Replace resume link");
        AppiumUtils.validatePageText(CommonPageData.UPLOAD_A_RESUME_TXT,CommonPageData.UPLOAD_A_RESUME_DESCRIPTION,CommonPageData.RESUME_SIZE_TXT);
        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RESUME_OVERSIZED_DOCX);
        AppiumUtils.validatePageText(RegistrationProcessData.FILE_LARGE_ERROR_MESSAGE);
        ExtentReportManager.logInfo("Validating the error messages with out over sized resume upload");
        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on Close Icon and landed on My Profile page");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT,MyProfilePageData.REPLACE_RESUME_TXT);
        ExtentReportManager.logInfo("validated the My Profile and Replace Resume text");

        for (String[] data : RegistrationProcessData.uploadResumeData) {
            String fileName = data[0];
            myProfilePage.clickReplaceResume();
            registerCandidatePage.uploadFileFromDevice(fileName);
            AppiumUtils.validatePageText(fileName,RegistrationProcessData.RESUME_UPLOADED);
            ExtentReportManager.logInfo("Validating the messages with valid resume upload with "+fileName);
        }

    }

    @Test (dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerAsACandidateAndValidateProgressBarPercentageAndUpdatedDetails(String firstName,String lastName,String zipCode,String contactNumber,
                                                                     String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate with Email Id : "+GenericUtils.getRegisteredEmailId());
        homePage.clickAccountButton();
        ExtentReportManager.logInfo("clicked on Account button");
        accountPage.clickOnMyProfile();
        ExtentReportManager.logInfo("clicked on My Profile link");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("validated the Profile page text");
        AppiumUtils.validatePageText("70%");
        myProfilePage.clickPersonalDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on personal details edit button");
        AppiumUtils.validatePageText(MyProfilePageData.PERSONAL_DETAILS_TXT);
        ExtentReportManager.logInfo("validated the personal details text");
        myProfilePage.clearAndEnterCity(MyProfilePageData.CITY_VALUE);
        ExtentReportManager.logInfo("Entered the city : "+ MyProfilePageData.CITY_VALUE);
        myProfilePage.selectEducationLevel(MyProfilePageData.EDUCATIONLEVEL_VALUE);
        ExtentReportManager.logInfo("Selected the education level : "+ MyProfilePageData.EDUCATIONLEVEL_VALUE);
        myProfilePage.selectYearsOfExperience(MyProfilePageData.YEARS_OF_EXPERIENCE_VALUE);
        ExtentReportManager.logInfo("Selected the years of experience : "+ MyProfilePageData.YEARS_OF_EXPERIENCE_VALUE);
        myProfilePage.saveChanges();
        ExtentReportManager.logInfo("clicked on save changes button");
        AppiumUtils.validatePageText("85%");
        ExtentReportManager.logInfo("Profile bar percentage should be 85%");
        myProfilePage.clickEmploymentDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on employment details edit button");
        myProfilePage.clearAndEnterDesiredJobTitle(MyProfilePageData.DESIRED_JOB_TITLE);
        ExtentReportManager.logInfo("Entered the Desired job title :" + MyProfilePageData.DESIRED_JOB_TITLE);
        myProfilePage.selectAuthorizationToWorkInTheUS(MyProfilePageData.AUTHORIZATION_TO_WORK_IN_THE_US);
        ExtentReportManager.logInfo("Selected the authorization to work in the US : "+ MyProfilePageData.AUTHORIZATION_TO_WORK_IN_THE_US);
        myProfilePage.saveChanges();
        ExtentReportManager.logInfo("clicked on save changes button");
        AppiumUtils.validatePageText("95%");
        ExtentReportManager.logInfo("Profile bar percentage should be 95%");
        myProfilePage.clickPersonalDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on personal details edit button");
        myProfilePage.clickOnCityFieldAndClickCrossIcon();
        ExtentReportManager.logInfo("Clicked on city Field and Clicked on cross icon");
        myProfilePage.saveChanges();
        ExtentReportManager.logInfo("clicked on save changes button");
        AppiumUtils.validatePageText("90%");
        ExtentReportManager.logInfo("Profile bar percentage should be 90%");
        myProfilePage.clickEmploymentDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on employment details edit button");
        myProfilePage.clickOnDesiredJobFieldAndClickCrossIcon();
        ExtentReportManager.logInfo("Clicked on Desired job Field and Clicked on cross icon");
        myProfilePage.saveChanges();
        ExtentReportManager.logInfo("clicked on save changes button");
        AppiumUtils.validatePageText("85%");
        ExtentReportManager.logInfo("Profile bar percentage should be 85%");
    }

    @Test (dataProvider = "EmploymentDetailsData", dataProviderClass = MyProfilePageData.class)
    public void registerAsACandidateAndValidateEmploymentDetails(String firstName,String lastName,String zipCode,String contactNumber,
                                                                 String jobTitle,String salary, String desiredJobTitle,int jobType,String willingToTravel,String willingToRelocate,String driversLicense, String workAuthorization) throws IOException, InterruptedException {
        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
        ExtentReportManager.logInfo("Registered as a new candidate with Email Id : "+GenericUtils.getRegisteredEmailId());
        homePage.clickAccountButton();
        ExtentReportManager.logInfo("clicked on Account button");
        accountPage.clickOnMyProfile();
        ExtentReportManager.logInfo("clicked on My Profile link");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("validated the Profile page text");
        myProfilePage.clickAddDesiredJobTitle();
        ExtentReportManager.logInfo("clicked add desired job title link");
        AppiumUtils.validatePageText(MyProfilePageData.EMPLOYEMENT_DETAILS_TXT);
        ExtentReportManager.logInfo("validated the Employment details page text");
        myProfilePage.clickBackButton();
        ExtentReportManager.logInfo("clicked back button");
        myProfilePage.clickAddAuthorizationToWorkInTheUS();
        ExtentReportManager.logInfo("clicked add authorization to work in US link");
        AppiumUtils.validatePageText(MyProfilePageData.EMPLOYEMENT_DETAILS_TXT);
        ExtentReportManager.logInfo("validated the Employment details page text");
        myProfilePage.verifyAllJobTypesAndUpdatedInputTextInEmploymentDetails(jobType);
        ExtentReportManager.logInfo("verify all job types checked and updated input texts");
        myProfilePage.clickBackButton();
        ExtentReportManager.logInfo("clicked back button");
        myProfilePage.verifyAddDesiredJobTitleAndAddUSWorkAuthorisationLinks();
        ExtentReportManager.logInfo("verify links under Employment details section");
        myProfilePage.validateEmploymentDetailsInputValues(jobTitle,salary,willingToTravel,willingToRelocate,driversLicense,workAuthorization);
        ExtentReportManager.logInfo("validated Employment details input values");
        myProfilePage.clickEmploymentDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on employment details edit button");
        myProfilePage.editEmploymentDetailsInputFields(MyProfilePageData.CURRENT_JOB_TITLE,MyProfilePageData.SALARY,MyProfilePageData.DESIRED_JOB_TITLE,willingToTravel,willingToRelocate,driversLicense,workAuthorization);
        myProfilePage.saveChanges();
        myProfilePage.validateEmploymentDetailsInputValues(MyProfilePageData.CURRENT_JOB_TITLE,MyProfilePageData.SALARY,willingToTravel,willingToRelocate,driversLicense,workAuthorization);
        //myProfilePage.validateCurrentJobTitleAutoSuggest(jobTitle);
        //ExtentReportManager.logInfo("validate jobTitle auto suggest");
        myProfilePage.clickEmploymentDetailsEditButton();
        ExtentReportManager.logInfo("Clicked on employment details edit button ");
        myProfilePage.validateDesiredJobTileAutoSuggest(MyProfilePageData.DESIRED_JOB_TITLE);
        ExtentReportManager.logInfo(" validate desired jobTitle auto suggest");
        myProfilePage.verifyDriversLicenseDropDownValues(MyProfilePageData.relocateOrDriversLicenseDropDownValues);
        ExtentReportManager.logInfo("validate driver license drop down values");
        myProfilePage.verifyWillingToRelocateDropDownValues(MyProfilePageData.relocateOrDriversLicenseDropDownValues);
        ExtentReportManager.logInfo("validate willing to relocate drop down values");
        myProfilePage.verifyWillingToTravelDropDownValues(MyProfilePageData.willingToTravelDropDownValues);
        ExtentReportManager.logInfo("validate willing to travel down values");
        myProfilePage.verifyAuthorizationToWorkInUSFromList(MyProfilePageData.authorizationToWorkInUS);
        ExtentReportManager.logInfo("validate work in US authorization drop down values");
        myProfilePage.clearAllEmploymentDetailsInputFieldsAndEnterInputsClickOnCrossIcon(jobTitle,desiredJobTitle,jobType);
        ExtentReportManager.logInfo("clear all employment details input values and edit input");
        myProfilePage.selectSalaryFromList(salary);
        myProfilePage.saveChanges();
        ExtentReportManager.logInfo("clicked on save changes button");
        AppiumUtils.scrollAndValidateErrorMessages(getDriver(), MyProfilePageData.employmentDetailsErrorMessages);
        ExtentReportManager.logInfo("verify inline error messages");
    }
    @Test (dataProvider = "personalDetailsData", dataProviderClass = MyProfilePageData.class)
    public void registerAsACandidateAndValidatePersonalDetails(String firstName,String lastName,String zipCode,String contactNumber,
                                                               String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
            homePage.clickRegisterNow();
            ExtentReportManager.logInfo("clicked on Register Now link");
            registerCandidatePage.registerAsAFullCandidate(RegistrationProcessData.CV2_PDF, firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);
            ExtentReportManager.logInfo("Registered as a new candidate with Email Id : "+GenericUtils.getRegisteredEmailId());
            homePage.clickAccountButton();
            ExtentReportManager.logInfo("clicked on Account button");
            accountPage.clickOnMyProfile();
            ExtentReportManager.logInfo("clicked on My Profile link");
            AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
            ExtentReportManager.logInfo("validated the Profile page text");
            myProfilePage.clickAddLocationLink();
            ExtentReportManager.logInfo("clicked add location link");
            AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
            ExtentReportManager.logInfo("validated the Profile page text");
            myProfilePage.clickBackButton();
            ExtentReportManager.logInfo("clicked on back button");
            myProfilePage.clickAddYearsOfExperienceLink();
            ExtentReportManager.logInfo("clicked add location link");
            AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
            ExtentReportManager.logInfo("validated the Profile page text");
            myProfilePage.clickBackButton();
            ExtentReportManager.logInfo("clicked on back button");
            myProfilePage.validatePersonalDetailsInputValues(firstName,zipCode,contactNumber);
            ExtentReportManager.logInfo("validate personal details input values");
            myProfilePage.clickPersonalDetailsEditButton();
            ExtentReportManager.logInfo("clicked on personal details edit button");
            myProfilePage.validatePersonalDetailsFields(MyProfilePageData.invalidPersonalDetails);
            myProfilePage.clearAndEditPersonalDetails(MyProfilePageData.FIRSTNAME,MyProfilePageData.LASTNAME, MyProfilePageData.ZIPCODE,MyProfilePageData.CONTACT_NUMBER,MyProfilePageData.CITY_VALUE);
            ExtentReportManager.logInfo("edit personal details");
            myProfilePage.saveChanges();
            myProfilePage.clickBackButton();
            ExtentReportManager.logInfo("clicked on back button");
            myProfilePage.validatePersonalDetailsInputValues(MyProfilePageData.FIRSTNAME,MyProfilePageData.ZIPCODE,MyProfilePageData.CONTACT_NUMBER);
            myProfilePage.validatePersonalDetailsLocation(MyProfilePageData.CITY_VALUE);
            myProfilePage.clickPersonalDetailsEditButton();
            ExtentReportManager.logInfo("clicked on personal details edit button");
            myProfilePage.verifyYearsOfExperienceDropDownValues(MyProfilePageData.yearsOfExperienceDropDownValues);
            myProfilePage.verifyEducationalLevelDropDownValues(MyProfilePageData.educationLevelDropDownValues);
            myProfilePage.clearAllPersonalDetailsInputs();
            ExtentReportManager.logInfo("clear all personal details input values");
            myProfilePage.saveChanges();
            AppiumUtils.scrollAndValidateErrorMessages(getDriver(),MyProfilePageData.personalDetailsErrorMessages);
            ExtentReportManager.logInfo("inline error message validation");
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
