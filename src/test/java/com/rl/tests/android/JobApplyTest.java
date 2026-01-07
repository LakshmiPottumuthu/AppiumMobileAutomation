package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.*;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import com.rl.utils.GenericUtils;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import java.io.IOException;

public class JobApplyTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private RegisterCandidatePage registerCandidatePage;
    private MyProfilePage myProfilePage;
    private CommonPage commonPage;
    private JobApplyPage jobApplyPage;
    private JobSearchPage jobSearchPage;
    private boolean isFirstTest = true;
    private WebElement frameLayout;
    private final String password = ConfigLoader.getPassword();

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
        jobSearchPage = new JobSearchPage(getDriver());
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        myProfilePage = new MyProfilePage(getDriver());
        commonPage = new CommonPage(getDriver());
        jobApplyPage = new JobApplyPage(getDriver());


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

    @Test(dataProvider = "successfullRegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void validationOfInternalJobApplyAsAExistingCandidate(String firstName, String lastName, String zipCode, String contactNumber,
                                                                 String jobTitle, String salary, int jobType,
                                                                 String availability, String willingToTravel,
                                                                 String willingToRelocate, String driversLicense) throws IOException, InterruptedException {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        ExtentReportManager.logInfo("Click on Login button on home page");

        loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(), ConfigLoader.getPassword());
        ExtentReportManager.logInfo("Login successful");
        homePage.performSearchWithFilters(JobSearchProcessData.CUSTOMER_SERVICE_REP, "");
        AppiumUtils.validatePageText(JobSearchProcessData.CUSTOMER_SERVICE_REP + "Expected job should be displayed on job search results page");
        jobSearchPage.clickApplyNowButton();
        ExtentReportManager.logInfo("clicked apply now button");
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);
        AppiumUtils.validatePageText(MyProfilePageData.REPLACE_RESUME_TXT, "Expected replace resume text");
        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        myProfilePage.clickReplaceResume();
        ExtentReportManager.logInfo("clicked on Replace resume link");
        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RL_TEXT_TXT);
        registerCandidatePage.validateResumeUploadedSuccessfullyMessages(RegistrationProcessData.RL_TEXT_TXT);
        for (String[] data : RegistrationProcessData.uploadResumeData) {
            String fileName = data[0];
            registerCandidatePage.replaceFileFromDevice(fileName);
            registerCandidatePage.validateResumeUploadedSuccessfullyMessages(fileName);
            ExtentReportManager.logInfo("Validating the messages with valid resume upload with " + fileName);
        }
        jobApplyPage.clickCoverLetterShowBtn();
        jobApplyPage.isCoverLetterTextVisible();
        AppiumUtils.ClickOnCrossButton(getDriver());
        jobApplyPage.validateCoverLetterSectionIsEmpty();
        jobApplyPage.validateEditCoverLetter();
        jobApplyPage.validateSaveCoverLetterButton();
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);

        registerCandidatePage.fillAndSubmitPage4Form(availability, willingToTravel, willingToRelocate, driversLicense);

        homePage.verifyLoginLinkShouldNotVisible();
        homePage.verifyRegisterNowShouldNotVisible();
        ExtentReportManager.logInfo("Candidate registered successfully");
        AppiumUtils.validatePageText(JobApplyPageData.JOB_SUCCESSFUL_APPLY_TXT, "Expected application sent successful message");

    }

    @Test(dataProvider = "successfullRegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void applyForInternalJobAsALoggedOutCandidate(String firstName, String lastName, String zipCode, String contactNumber,
                                                         String jobTitle, String salary, int jobType,
                                                         String availability, String willingToTravel,
                                                         String willingToRelocate, String driversLicense) throws IOException, InterruptedException {
        {
            homePage.performSearchWithFilters(JobSearchProcessData.CUSTOMER_SERVICE_REP, "");
            AppiumUtils.validatePageText(JobSearchProcessData.CUSTOMER_SERVICE_REP + "Expected job should be displayed on job search results page");
            jobSearchPage.clickApplyNowButton();
            ExtentReportManager.logInfo("clicked apply now button");
            AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
            ExtentReportManager.logInfo("Click on Login button on home page");

            loginPage.enterCredentialsAndLogin(ConfigLoader.getEmailId(), ConfigLoader.getPassword());
            ExtentReportManager.logInfo("Login successful");
            AppiumUtils.validatePageText(MyProfilePageData.REPLACE_RESUME_TXT, "Expected replace resume text");
            registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
            ExtentReportManager.logInfo("Resume uploaded successfully");
            myProfilePage.clickReplaceResume();
            ExtentReportManager.logInfo("clicked on Replace resume link");
            registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RL_TEXT_TXT);
            registerCandidatePage.validateResumeUploadedSuccessfullyMessages(RegistrationProcessData.RL_TEXT_TXT);
            for (String[] data : RegistrationProcessData.uploadResumeData) {
                String fileName = data[0];
                registerCandidatePage.replaceFileFromDevice(fileName);
                registerCandidatePage.validateResumeUploadedSuccessfullyMessages(fileName);
                ExtentReportManager.logInfo("Validating the messages with valid resume upload with " + fileName);
            }
            jobApplyPage.clickCoverLetterShowBtn();
            jobApplyPage.isCoverLetterTextVisible();
            AppiumUtils.ClickOnCrossButton(getDriver());
            jobApplyPage.validateCoverLetterSectionIsEmpty();
            jobApplyPage.validateEditCoverLetter();
            jobApplyPage.validateSaveCoverLetterButton();
            registerCandidatePage.clickOnNextButton();

            registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle, salary, jobType);

            registerCandidatePage.fillAndSubmitPage4Form(availability, willingToTravel, willingToRelocate, driversLicense);

            homePage.verifyLoginLinkShouldNotVisible();
            homePage.verifyRegisterNowShouldNotVisible();
            ExtentReportManager.logInfo("Candidate registered successfully");
            AppiumUtils.validatePageText(JobApplyPageData.JOB_SUCCESSFUL_APPLY_TXT, "Expected job application sent message");
        }
    }
}
