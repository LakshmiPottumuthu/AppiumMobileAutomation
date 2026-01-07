package com.cvl.tests.android;


import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.CommonPageData;
import com.rl.testData.LoginPageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.*;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;
import java.io.IOException;
import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;

public class RegisterCandidateTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(com.rl.tests.android.RegisterCandidateTest.class);

    private RegisterCandidatePage registerCandidatePage;
    private TermsAndConditionsPage termsAndConditionsPage;
    private HeadersAndFootersPage headersAndFootersPage;
    private PrivacyPolicyPage privacyPolicyPage;
    private WebElement frameLayout;
    private HomePage homePage;
    private LoginPage loginPage;
    private CommonPage commonPage;
    private boolean isFirstTest = true;
    private final String password = ConfigLoader.getPassword();
    private final String emailId = ConfigLoader.getEmailId();


    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        registerCandidatePage = new RegisterCandidatePage(getDriver());
        homePage = new HomePage(getDriver());
        commonPage = new CommonPage(getDriver());
        loginPage = new LoginPage(getDriver());
        termsAndConditionsPage = new TermsAndConditionsPage(getDriver());
        privacyPolicyPage = new PrivacyPolicyPage(getDriver());
        headersAndFootersPage = new HeadersAndFootersPage(getDriver());

        // Skip launching the app for the first test method
        if (isFirstTest) {
            isFirstTest = false;  // Set to false after the first test, skipping app launch
        } else {
            // For subsequent tests, launch the app
            AppiumUtils.restartAppWithClearedData(getDriver());
            AppiumUtils.startAppActivity(getDriver());
        }
        AppiumUtils.initializeWait(getDriver());
        GesturesUtils.initializeWait(getDriver());
        frameLayout = AppiumUtils.getContentFrame();
        AppiumUtils.verifyFrameLayout(frameLayout);
        commonPage.clickRemindMeLaterLink();
    }

    @Test
    public void verifyEmailAndPasswordErrorMessages() {
        registerCandidatePage.launchRegistrationPageFromLogin();
        for (String[] data : RegistrationProcessData.emailPasswordData) {
            String emailValue = data[0];
            String passwordValue = data[1];
            String expectedEmailErrorMessage = data[2];
            String expectedPasswordErrorMessage = data[3];
            registerCandidatePage.enterAndValidateRegistrationDetails(emailValue, passwordValue, expectedEmailErrorMessage, expectedPasswordErrorMessage);
            ExtentReportManager.logInfo("Email Id :" + emailValue + " and Password :" + passwordValue + " and Error Messages : " + expectedEmailErrorMessage + "," + expectedPasswordErrorMessage);
        }
    }
    @Test
    public void validateLinksOnRegistrationPageOne() {
        registerCandidatePage.launchRegistrationPageFromLogin();

        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        ExtentReportManager.logInfo("Clicked on Login link and validated the Text");

        AppiumUtils.waitAndClick(RegistrationProcessData.REGISTER_HERE_LNK);
        AppiumUtils.validatePageText(RegistrationProcessData.REGISTER_PAGE_TITLE, RegistrationProcessData.ALREADY_HAVE_AN_ACCOUNT_TEXT, RegistrationProcessData.MINIMUM_6_CHARACTERS_TEXT, RegistrationProcessData.TERMS_CONDITION_TEXT);
        ExtentReportManager.logInfo("Clicked on Register here link and validated the Page Text");

        AppiumUtils.waitAndClick(RegistrationProcessData.LOGIN_HERE_LNK);
        AppiumUtils.validatePageText(LoginPageData.CANDIDATE_LOGIN_TEXT);
        ExtentReportManager.logInfo("Clicked on Login here link and validated the Page Text");

    }
    @Test
    public void checkPasswordVisibilityToggleBehavior() {
        homePage.clickRegisterNow();

        registerCandidatePage.enterPassword(password);
        ExtentReportManager.logInfo(String.format("Entered the Password: %s", password));

        registerCandidatePage.validatePasswordNotVisibile(password);
        ExtentReportManager.logInfo("Password is not visible to the user initially");

        registerCandidatePage.clickOnPasswordVisibilityToggle();
        ExtentReportManager.logInfo("Clicked on password visibility toggle");

        registerCandidatePage.validatePasswordIsVisible(password);
        ExtentReportManager.logInfo("Password is visible to the user after toggle");

        registerCandidatePage.clickOnBackButton();
        ExtentReportManager.logInfo("clicked on back button");
        homePage.clickLoginLink();
        ExtentReportManager.logInfo("Home screen is visible to user");
    }

    @Test
    public void registerACandidateWithExistingCredentials() {
        registerCandidatePage.launchRegistrationPageFromLogin();

        registerCandidatePage.enterDetailsAndRegister(emailId, password);
        AppiumUtils.validatePageText(RegistrationProcessData.THIS_EMAIL_ALREADY_EXISTS);
        ExtentReportManager.logInfo("Validating the error messages for already registered candidate Trying to Register again");

        registerCandidatePage.clickAndEnterEmailAddress(emailId);
        registerCandidatePage.validateEmailFieldIsEmptyAfterCrossClick();
        ExtentReportManager.logInfo("Clicked the cross icon on the email address field and the field is empty");

        registerCandidatePage.clickAndEnterPassword(password);
        registerCandidatePage.validatePasswordFieldIsEmptyAfterCrossClick();
        ExtentReportManager.logInfo("Clicked the cross icon on the password address field and the field is empty");

        registerCandidatePage.verifyRegisterButtonIsNotClickable();
        ExtentReportManager.logInfo("Register button is not clickable");

    }

    @Test
    public void validateCrossButtonAndResumeUploadMessages() throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();

        registerCandidatePage.enterDetailsAndRegister(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.validateResumeUploadPageText();
        AppiumUtils.validatePageText(CommonPageData.UPLOAD_A_RESUME_TXT,CommonPageData.UPLOAD_A_RESUME_DESCRIPTION,CommonPageData.RESUME_SIZE_TXT);

        registerCandidatePage.clickOnNextButton();

        AppiumUtils.validatePageText(RegistrationProcessData.RESUME_IS_REQUIRED);
        ExtentReportManager.logInfo("Validating the error messages with out resume upload");

        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on cross button and Home screen is visible to user");

        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");
        registerCandidatePage.enterDetailsAndRegister(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RESUME_OVERSIZED_DOCX);
        AppiumUtils.validatePageText(RegistrationProcessData.FILE_LARGE_ERROR_MESSAGE);
        ExtentReportManager.logInfo("Validating the error messages with out oversized resume upload");

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        registerCandidatePage.validateResumeUploadedSuccessfullyMessages(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Validating the messages with valid resume upload with pdf extension");

        for (String[] data : RegistrationProcessData.uploadResumeData) {
            String fileName = data[0];
            registerCandidatePage.replaceFileFromDevice(fileName);
            registerCandidatePage.validateResumeUploadedSuccessfullyMessages(fileName);
            ExtentReportManager.logInfo("Validating the messages with valid resume upload with "+fileName);
        }
        registerCandidatePage.clickOnNextButton();
    }

    @Test
    public void validateRegistrationPage3ErrorMessages() throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterDetailsAndRegister(GenericUtils.generateRandomEmail(), password);

       // registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RL_EMPTY_DATA_TXT);
        registerCandidatePage.clickOnNextButton();
        registerCandidatePage.validatePage3Text();

        registerCandidatePage.clickOnNextButton();
        registerCandidatePage.validatePage3ErrorMessages();
        ExtentReportManager.logInfo("Clicking the Next button without entering any values to validate the error messages.");

        registerCandidatePage.fillAndSubmitPage3Form("74bn7$^%", "76grf64", "4356436", "16102448904", "35325345", "$20,001 - $30,000", 2);
        AppiumUtils.scrollAndValidateErrorMessages(getDriver(), "Please enter a valid zip code", "Please enter a valid contact number");
        ExtentReportManager.logInfo("Entering invalid ZIP code and Contact Number for validation");

        registerCandidatePage.fillAndSubmitPage3Form(" ", " ", " ", " ", " ", "", 0);
        registerCandidatePage.validatePage3ErrorMessages();
        ExtentReportManager.logInfo("Entering empty values for error messages validation");

        registerCandidatePage.fillAndSubmitPage3Form("37&h jsdh", "^76g rf64", "%&*^%$(&*", "$£%$965643898676tyvcxs", "353^%$%^25345", "$20,001 - $30,000", 1);
        AppiumUtils.scrollAndValidateErrorMessages(getDriver(), "Please enter a valid zip code", "Please enter a valid contact number");
        ExtentReportManager.logInfo("Entering invalid ZIP code and Contact Number for validation");
    }

    @Test
    public void validationOfResumeParsingValuesOnPage3() throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterDetailsAndRegister(GenericUtils.generateRandomEmail(), password);

        //registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.RL_TEXT_TXT);
        registerCandidatePage.clickOnNextButton();
        //registerCandidatePage.validateTheResumeParseValuesOnPage3(RegistrationProcessData.RL_TEXT_TXT);
        registerCandidatePage.selectJobType();
        registerCandidatePage.clickOnNextButton();
        registerCandidatePage.clickOnCompleteYourProfile();
        homePage.verifyLoginLinkShouldNotVisible();
        homePage.verifyRegisterNowShouldNotVisible();

    }

    @Test(dataProvider = "successfullRegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerCandidateSuccessfullyWithPage4Details(String firstName,String lastName,String zipCode,String contactNumber,
                                                              String jobTitle,String salary,int jobType,
                                                              String availability,String willingToTravel,
                                                              String willingToRelocate,String driversLicense) throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);

        registerCandidatePage.fillAndSubmitPage4Form(availability, willingToTravel, willingToRelocate, driversLicense);

        homePage.verifyLoginLinkShouldNotVisible();
        homePage.verifyRegisterNowShouldNotVisible();
        ExtentReportManager.logInfo("Candidate registered successfully");

    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void registerCandidateSuccessfullyWithOutPage4Details(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);

        registerCandidatePage.validatePage4Text();
        registerCandidatePage.clickOnCompleteYourProfile();
        homePage.verifyLoginLinkShouldNotVisible();
        homePage.verifyRegisterNowShouldNotVisible();
        ExtentReportManager.logInfo("Candidate registered successfully");
        AppiumUtils.clickOnBackButton(getDriver());
        homePage.verifyLoginLinkShouldNotVisible();
    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void validatePage4DropdownValues(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);

        registerCandidatePage.validatePage4Text();
        for (String[] data : RegistrationProcessData.relocateOrDriversLicenseDropDownValues) {
            registerCandidatePage.verifyDriversLicenseDropDownValues(data);
        }
        for (String[] data : RegistrationProcessData.relocateOrDriversLicenseDropDownValues) {
            registerCandidatePage.verifyWillingToRelocateDropDownValues(data);
        }
        for (String[] data : RegistrationProcessData.willingToTravelDropDownValues) {
            registerCandidatePage.verifyWillingToTravelDropDownValues(data);
        }
        for (String[] data : RegistrationProcessData.availabilityDropDownValues) {
            registerCandidatePage.verifyAvailabilityDropdownValues(data);
        }

    }

    @Test(dataProvider = "page3RegistrationData", dataProviderClass = RegistrationProcessData.class)
    public void clickOnCrossIconPage4(String firstName,String lastName,String zipCode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        registerCandidatePage.launchRegistrationPageFromLogin();
        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), password);

        registerCandidatePage.uploadFileFromDevice(RegistrationProcessData.CV2_PDF);
        ExtentReportManager.logInfo("Resume uploaded successfully");
        registerCandidatePage.clickOnNextButton();

        registerCandidatePage.fillAndSubmitPage3Form(firstName, lastName, zipCode, contactNumber, jobTitle,salary, jobType);

        homePage.clickBackLink();
        ExtentReportManager.logInfo("clicked on cross button and Home screen is visible to user");

        homePage.clickRegisterNow();
        ExtentReportManager.logInfo("clicked on Register Now link");

        registerCandidatePage.enterAndValidateRegistrationDetails(GenericUtils.getRegisteredEmailId(), password);
        AppiumUtils.validatePageText(RegistrationProcessData.THIS_EMAIL_ALREADY_EXISTS);
    }

    @Test
    public void verifyNavigationToLoginPageFromRegistrationPage() {
        //navigating to register page
        homePage.clickRegisterNow();
        //navigating to login page
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        // Close the page after verification
        homePage.clickBackLink();
    }

    @Test
    public void verifyTermsAndConditionsAndPrivacyPolicy() {
        homePage.clickRegisterNow();
        AppiumUtils.validatePageText(RegistrationProcessData.REGISTER_PAGE_TITLE);
        AppiumUtils.waitAndClick(CommonPageData.TERMS_AND_CONDITIONS_LNK);
        AppiumUtils.validatePageText(RegistrationProcessData.TERMS_CONDITIONS_PAGE_TITLE);
        headersAndFootersPage.verifyAppLogo();
        headersAndFootersPage.verifySearchJobsIcon();
        AppiumUtils.validatePageText(RegistrationProcessData.TERMS_CONDITIONS_SUB_TEXT);
        termsAndConditionsPage.scrollToBottom();
        termsAndConditionsPage.clickOnCloseIcon();
        AppiumUtils.waitAndClick(CommonPageData.PRIVACY_POLICY_LNK);
        AppiumUtils.validatePageText(RegistrationProcessData.PRIVACY_POLICY_PAGE_TITLE);
        privacyPolicyPage.scrollToBottom();
        privacyPolicyPage.clickOnCloseIcon();
        AppiumUtils.waitAndClick(CommonPageData.PRIVACY_POLICY_LNK);
        privacyPolicyPage.clickPrivacyNoticeToCaliforniaResidents();
        privacyPolicyPage.verifyPrivacyNoticeToCaliforniaResidents();
        privacyPolicyPage.clickOnCloseIcon();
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

