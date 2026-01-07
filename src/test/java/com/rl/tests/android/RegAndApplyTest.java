package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.JobSearchProcessData;
import com.rl.testData.MyProfilePageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.ConfigLoader;
import com.rl.utils.ExtentReportManager;
import com.rl.utils.GenericUtils;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import java.io.IOException;

public class RegAndApplyTest extends BaseTest {

    private static final Logger logger = Logger.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private HomePage homePage;
    private CommonPage commonPage;
    private JobSearchPage jobSearchPage;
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

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerAndApplyForStandardJob(String firstName,String lastName,String zipCode,String contactNumber,
                                               String jobTitle,String salary,int jobType) throws IOException, InterruptedException {

        homePage.performSearchWithFilters(JobSearchProcessData.NON_EXTERNAL_TEST_JOB, "");
        jobSearchPage.clickOnJobCardTitleAndApplyNow(JobSearchProcessData.NON_EXTERNAL_TEST_JOB);
        //AppiumUtils.waitAndClick(RegistrationProcessData.BACK_TO_SEARCH_RESULTS);
        //ExtentReportManager.logInfo("Validated back to search results");
        jobSearchPage.validateJobBanner();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);

        AppiumUtils.validatePageText(RegistrationProcessData.YOUR_APPLICATION_HAS_BEEN_SENT);
        AppiumUtils.validatePageText(RegistrationProcessData.YOUR_APPLIED_FOR_TEXT);
        registerCandidatePage.validateRegistrationPage4Details();
        AppiumUtils.waitAndClick(RegistrationProcessData.COMPLETE_PROFILE);
        ExtentReportManager.logInfo("Clicked on complete profile");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("My profile page validation");

    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerAndApplyWithApplicationQuestions(String firstName,String lastName,String zipCode,String contactNumber,
                                               String jobTitle,String salary,int jobType) throws IOException, InterruptedException {

        homePage.performSearchWithFilters(JobSearchProcessData.NON_EXTERNAL_TEST_JOB, "");
        jobSearchPage.clickOnJobCardTitleAndApplyNow(JobSearchProcessData.NON_EXTERNAL_TEST_JOB);
        jobSearchPage.validateJobBanner();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);
        //registerCandidatePage.submitApplicationQuestions();
        AppiumUtils.validatePageText(RegistrationProcessData.YOUR_APPLICATION_HAS_BEEN_SENT);
        AppiumUtils.validatePageText(RegistrationProcessData.YOUR_APPLIED_FOR_TEXT);
        registerCandidatePage.validateRegistrationPage4Details();
        AppiumUtils.waitAndClick(RegistrationProcessData.COMPLETE_PROFILE);
        ExtentReportManager.logInfo("Clicked on complete profile");
        AppiumUtils.validatePageText(MyProfilePageData.MY_PROFILE_TXT);
        ExtentReportManager.logInfo("My profile page validation");
    }

}
