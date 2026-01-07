package com.rl.pages.android;

import com.rl.testData.CommonPageData;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.*;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class RegisterCandidatePage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    //Locators
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_register_email_field\"]")
    WebElement emailAddressField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_register_password_field\"]")
    WebElement passwordField;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Register\"]")
    WebElement registerButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_register_back\"]")
    WebElement backButton;
    @FindBy(xpath = "//android.widget.ToggleButton[@resource-id=\"ux_general_show_password\"]")
    WebElement passwordToggle;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Next\"]")
    WebElement nextButton;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_your_details_first_name\"]")
    WebElement firstNameField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_your_details_last_name\"]")
    WebElement lastNameField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_your_details_zip_code\"]")
    WebElement zipcodeField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_your_details_contact_number\"]")
    WebElement contactNumberField;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"ux_your_details_job_title\"]")
    WebElement currentJobTitle;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Job type , Permanent, Temporary, Contract, Part Time, Apprenticeship\"]/android.view.ViewGroup/android.widget.CheckBox[2]/android.view.ViewGroup/android.view.ViewGroup")
    WebElement temporaryCheckBox;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Complete your Profile\"]")
    WebElement completeYourProfile;
    @FindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Show roots\"]")
    WebElement showRoots;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Downloads\"]")
    WebElement downloads;
    @FindBy(xpath = "//android.widget.TextView[@text='Availability/Notice period']")
    WebElement availabilityDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text='Willing to travel…']")
    WebElement willingToTravelDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text='Willing to relocate']")
    WebElement willingToRelocateDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Driver's license\"]")
    WebElement driversLicenseDropDown;
    @FindBy(xpath = "(//android.widget.TextView[@text=\"*\"])")
    WebElement applicationQuestions;



    // Constructor
    public RegisterCandidatePage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void enterEmailAddress(String email) {
        AppiumUtils.clearAndEnterInput(emailAddressField, email);
    }

    public void enterPassword(String password) {
        AppiumUtils.clearAndEnterInput(passwordField, password);
    }
    public void clickAndEnterEmailAddress(String email) {
        AppiumUtils.waitAndClick(emailAddressField);
        AppiumUtils.clearAndEnterInput(emailAddressField, email);
    }

    public void clickAndEnterPassword(String password) {
        AppiumUtils.waitAndClick(passwordField);
        AppiumUtils.clearAndEnterInput(passwordField, password);
    }

    public void clickOnRegister() {
        AppiumUtils.waitAndClick(registerButton);
    }

    public void clickOnPasswordVisibilityToggle() {
        AppiumUtils.waitAndClick(passwordToggle);
    }

    public void launchRegistrationPageFromLogin() {
        AppiumUtils.waitAndClick(CommonPageData.LOGIN_LNK);
        AppiumUtils.waitAndClick(RegistrationProcessData.REGISTER_HERE_LNK);
    }

    public void enterAndValidateRegistrationDetails(String email, String password, String... expectedMessages) {
        enterDetailsAndRegister(email, password);
        for (String message : expectedMessages) {
            AppiumUtils.validatePageText(message);
        }
    }

    public void enterDetailsAndRegister(String email, String password) {
        // Clear and enter email
        enterEmailAddress(email);
        // Clear and enter password
        enterPassword(password);
        GesturesUtils.scrollToElementByText(driver, "Register");
        // Click the Login button
        clickOnRegister();
    }
    public void validateEmailFieldIsEmptyAfterCrossClick() {
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(emailAddressField,"example@gmail.com");
    }

    public void validatePasswordFieldIsEmptyAfterCrossClick() {
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(passwordField,"");
    }
    public void clickOnSelectFileFromDevice() {
        // Open the file picker
        AppiumUtils.waitAndClick(CommonPageData.SELECT_FROM_DEVICE);
        AppiumUtils.waitAndClick(showRoots);
        AppiumUtils.waitAndClick(downloads);

    }

    public void uploadFile(String path) throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testfiles/" + path;
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("File not found at " + filePath);
        }
        ((AndroidDriver) driver).pushFile("/sdcard/Download/" + path, file);

        driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"" + path + "\")")).click();
    }

    public void uploadFileFromDevice(String path) throws IOException, InterruptedException {
        clickOnSelectFileFromDevice();
        uploadFile(path);
        Thread.sleep(5000);
    }

    public void replaceFileFromDevice(String path) throws IOException, InterruptedException {
        AppiumUtils.waitAndClick(RegistrationProcessData.REPLACE);
        uploadFile(path);
        Thread.sleep(3000);
    }

    public void validateResumeUploadPageText() {
        AppiumUtils.validatePageText("Upload your Resume",
                "Step 2 of 4: Your resume (required)",
                "We can pre-fill your details using your resume");
    }
    public void validatePage3Text() {
        AppiumUtils.validatePageText("Let's complete your Profile",
                "Step 3 of 4: Your details",
                "Personal Details (Required)");
    }
    public void validatePage4Text() {
        AppiumUtils.validatePageText("Just a Few More Details",
                "Step 4 of 4: Preferences");
    }

    public void clickOnNextButton() {
        GesturesUtils.scrollToElementByText(driver, "Next");
        AppiumUtils.waitAndClick(nextButton);
    }

    public void clickOnCompleteYourProfile() {
        AppiumUtils.waitAndClick(completeYourProfile);
    }

    public void validateResumeUploadedSuccessfullyMessages(String filename) {
        AppiumUtils.validatePageText(filename, RegistrationProcessData.REPLACE,RegistrationProcessData.RESUME_UPLOADED);
    }

    public void enterFirstName(String firstName) {
        GesturesUtils.scrollToElementByText(driver, "Personal Details (Required)");
        AppiumUtils.clearAndEnterInput(firstNameField, firstName);
    }

    public void enterLatName(String lastName) {
        AppiumUtils.clearAndEnterInput(lastNameField, lastName);
    }

    public void enterZipcode(String zipcode) {
        AppiumUtils.clearAndEnterInput(zipcodeField, zipcode);
    }

    public void enterContactNumber(String number) {
        AppiumUtils.clearAndEnterInput(contactNumberField, number);
    }

    public void enterCurrentJobTitle(String title) {
        GesturesUtils.scrollToElementByText(driver, "Employment Details (Required)");
        AppiumUtils.clearAndEnterInput(currentJobTitle, title);
    }

    public void selectSalaryFromList(String salary) {
        GesturesUtils.scrollToElementByText(driver, RegistrationProcessData.EXPECTED_SALARY_DD_TEXT);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(RegistrationProcessData.EXPECTED_SALARY_DD_TEXT, salary);
    }

    public void selectAvailabilityFromList(String availability) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(RegistrationProcessData.AVAILABILITY_DD_TEXT, availability);
    }
    public void selectWillingToTravelFromList(String willingToTravel) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(RegistrationProcessData.WILLING_TO_TRAVEL_DD_TEXT, willingToTravel);
    }
    public void selectWillingToRelocateFromList(String willingToRelocate) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(RegistrationProcessData.WILLING_TO_RELOCATE_DD_TEXT, willingToRelocate);
    }

    public void selectDriversLicenseFromList(String driversLicense) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(driversLicenseDropDown, driversLicense);
    }

    public void selectJobType() {
        AppiumUtils.waitAndClick(temporaryCheckBox);
    }

    public void validatePage3ErrorMessages() {
        // Reusable validation logic for error messages
        AppiumUtils.scrollAndValidateErrorMessages(driver, "Please enter your first name",
                "Please enter your last name", "Please enter a zip code",
                "Please enter a contact number", "Please enter your current/previous job title",
                "Please select at least 1 job type");
    }

    public void fillAndSubmitPage3Form(String firstName, String lastName, String zipcode, String contactNumber, String jobTitle, String salary, int jobType) {
        enterFirstName(firstName);
        enterLatName(lastName);
        enterZipcode(zipcode);
        enterContactNumber(contactNumber);
        enterCurrentJobTitle(jobTitle);
        if (salary != null && !salary.equals("")) {
            selectSalaryFromList(salary);

        }
//        if (jobType > 0) {
//            selectJobType();
//        }
        clickOnNextButton();
    }

    public void registerAsAFullCandidate(String path, String firstName,String lastName,String zipcode,String contactNumber,String jobTitle,String salary,int jobType) throws IOException, InterruptedException {
        enterAndValidateRegistrationDetails(GenericUtils.generateRandomEmail(), ConfigLoader.getPassword(),"Upload your Resume");
        uploadFileFromDevice(path);
        validateResumeUploadedSuccessfullyMessages(path);
        clickOnNextButton();
        validatePage3Text();
        fillAndSubmitPage3Form(firstName,lastName,zipcode,contactNumber,jobTitle,salary,jobType);
        validatePage4Text();
        clickOnCompleteYourProfile();
    }

    public void validatePasswordIsVisible(String password) {
        AppiumUtils.validateFieldText(passwordField,password);
    }
    public void validatePasswordNotVisibile(String password) {
        AppiumUtils.validateFieldTextInvisible(passwordField,password);
    }
    public void clickOnBackButton() {
        AppiumUtils.waitAndClick(backButton);
    }
    public void verifyRegisterButtonIsNotClickable() {
        AppiumUtils.isElementNotClickable(registerButton);
    }

    public void verifyAvailabilityDropdownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,RegistrationProcessData.AVAILABILITY_DD_TEXT,expectedValues);
    }

    public void verifyWillingToTravelDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,RegistrationProcessData.WILLING_TO_TRAVEL_DD_TEXT,expectedValues);
    }
    public void verifyWillingToRelocateDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,RegistrationProcessData.WILLING_TO_RELOCATE_DD_TEXT,expectedValues);
    }
    public void verifyDriversLicenseDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,driversLicenseDropDown,expectedValues);
    }


    public void fillAndSubmitPage4Form(String availability, String willingToTravel, String willingToRelocate, String driversLicense) {
        selectAvailabilityFromList(availability);
        selectWillingToTravelFromList(willingToTravel);
        selectWillingToRelocateFromList(willingToRelocate);
        selectDriversLicenseFromList(driversLicense);
        clickOnCompleteYourProfile();
    }

    public void validateTheResumeParseValuesOnPage3(String filePath) {
        String resumePath = System.getProperty("user.dir") + "/src/test/resources/testfiles/" + filePath;
        Map<String, String> expectedValues = FileUtils.readValuesFromFile(resumePath);

        if (expectedValues.containsKey("First Name")) {
            AppiumUtils.validateFieldText(firstNameField, expectedValues.get("First Name"));
        } else if (expectedValues.containsKey("Last Name")) {
            AppiumUtils.validateFieldText(lastNameField, expectedValues.get("Last Name"));
        } else if (expectedValues.containsKey("Address")) {
            AppiumUtils.validateFieldText(zipcodeField, expectedValues.get("Address").split(",")[2].trim());
        } else if (expectedValues.containsKey("Phone")) {
            AppiumUtils.validateFieldText(contactNumberField, expectedValues.get("Phone"));
        } else if (expectedValues.containsKey("current Job Title")) {
            AppiumUtils.validateFieldText(currentJobTitle, expectedValues.get("current Job Title"));
        } else {
            System.err.println("Required field is missing");
        }

    }

    public void validateRegistrationPage4Details() {
        AppiumUtils.isElementDisplayed(availabilityDropDown);
        AppiumUtils.isElementDisplayed(willingToTravelDropDown);
        AppiumUtils.isElementDisplayed(willingToRelocateDropDown);
    }
}

