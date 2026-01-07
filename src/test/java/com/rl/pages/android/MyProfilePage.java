package com.rl.pages.android;

import com.rl.testData.MyProfilePageData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.GesturesUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyProfilePage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    String invalidPersonalDetailFirstName;
    String invalidPersonalDetailLastName;
    String invalidPersonalDetailContactNumber;
    String invalidPersonalDetailCity;
    //Locators
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Replace resume\"]")
    WebElement replaceResumeFieldBtn;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Add Location\"]")
    WebElement addLocationLink;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Add Education level\"]")
    WebElement addEducationLevelLink;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Add years of experience\"]")
    WebElement addYearsOfExperienceLink;
    @FindBy(xpath = "(//android.widget.TextView[@text=\"Edit\"])[1]")
    WebElement personalDetailsEditButton;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[1]")
    WebElement personalDetailsFirstNameField;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[2]")
    WebElement personalDetailsLastNameField;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[4]")
    WebElement personalDetailsZipcodeField;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[5]")
    WebElement personalDetailsContactNumberField;
    @FindBy(xpath = "//android.widget.EditText[@content-desc=\"City, State\"]")
    WebElement cityState;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[2]")
    WebElement desiredJobTitleField;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Education Level\"]")
    WebElement educationLevel;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Years of experience\"]")
    WebElement yearsOfExperience;
    @FindBy(xpath = "//*[contains(@text, 'Education Level')]")
    WebElement educationLevelDropDown;
    @FindBy(xpath = "//*[contains(@text, 'Years of experience')]")
    WebElement yearsOfExperienceDropDown;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Save changes\"]")
    WebElement saveChangesButton;
    @FindBy(xpath = "(//android.widget.TextView[@text=\"Edit\"])[2]")
    WebElement employmentDetailsEditButton;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Authorization to work in the U.S.\"]")
    WebElement authorizationToWorkInTheUSDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Personal Details \"]/following-sibling::android.widget.TextView[1]")
    WebElement personalDetailsNameInputText;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Personal Details \"]/following-sibling::android.widget.TextView[2]")
    WebElement personalDetailsEmailIDInputText;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Personal Details \"]/following-sibling::android.widget.TextView[3]")
    WebElement personalDetailsContactNumberInputText;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Personal Details \"]/following-sibling::android.widget.TextView[4]")
    WebElement personalDetailsZipcodeInputText;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Personal Details \"]/following-sibling::android.widget.TextView[5]")
    WebElement personalDetailsLocationInputText;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"text-input-outlined\"]")
    WebElement currentJobTitle;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Expected salary\"]")
    WebElement expectedSalary;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Add Desired job title\"]")
    WebElement addDesiredJobTitleLink;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Add US work authorization\"]")
    WebElement addUSWorkAuthorizationLink;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Driver's license\"]")
    WebElement driversLicenseDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Willing to travel\"]")
    WebElement willingToTravelDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Willing to relocate?\"]")
    WebElement willingToRelocateDropDown;
    @FindBy(xpath = "//android.widget.TextView[@text=\"Authorization to work in the U.S.\"]")
    WebElement workAuthorizationInUSDropDown;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Job type , Permanent, Temporary, Contract, Part Time, Apprenticeship\"]/android.view.ViewGroup/android.widget.CheckBox[2]/android.view.ViewGroup/android.view.ViewGroup")
    WebElement temporaryCheckBox;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[1]")
    WebElement employmentDetailsCurrentJobTitleInputText;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[2]")
    WebElement employmentDetailsExpectedSalaryInputText;
    @FindBy(xpath = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.view.ViewGroup[2]")
    WebElement employmentDetailsSelectedJobTypeInputText;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[3]")
    WebElement employmentDetailsWillingToTravelInputText;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[4]")
    WebElement employmentDetailsWillingToRelocateInputText;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[5]")
    WebElement employmentDetailsDrivingLicenseInputText;
    @FindBy(xpath = "//android.widget.TextView[contains(@text, \"Employment Details\")]/following-sibling::android.widget.TextView[6]")
    WebElement employmentDetailsAuthorisationToWorkInUSInputText;
    @FindBy(xpath = "//android.widget.CheckBox[@resource-id=\"Permanent\"]/android.view.ViewGroup/android.view.ViewGroup")
    WebElement permanentJobCheckBox;
    @FindBy(xpath = "//android.widget.CheckBox[@resource-id=\"Temporary\"]/android.view.ViewGroup")
    WebElement temporaryJobCheckBox;
    @FindBy(xpath = "//android.widget.CheckBox[@resource-id=\"Contract\"]/android.view.ViewGroup")
    WebElement contractJobCheckBox;
    @FindBy(xpath = "//android.widget.CheckBox[@resource-id=\"Part Time\"]/android.view.ViewGroup/android.view.ViewGroup")
    WebElement partTimeJobCheckBox;
    @FindBy(xpath = "//android.widget.CheckBox[@resource-id=\"Apprenticeship\"]/android.view.ViewGroup/android.view.ViewGroup")
    WebElement apprenticeshipJobCheckBox;


    // Constructor
    public MyProfilePage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    public void clickReplaceResume()
    {
        AppiumUtils.waitAndClick(replaceResumeFieldBtn);
    }
    public void clickAddLocationLink(){
        AppiumUtils.waitAndClick(addLocationLink);
    }
    public void clickAddDesiredJobTitle(){
        GesturesUtils.scrollToElementByText(driver,"Add Desired job title");
        AppiumUtils.waitAndClick(addDesiredJobTitleLink);
    }
    public void clickAddAuthorizationToWorkInTheUS(){AppiumUtils.waitAndClick(addUSWorkAuthorizationLink);}
    public void saveChanges(){
        AppiumUtils.waitAndClick(saveChangesButton);
    }
    public void validateEmploymentDetailsInputValues(String jobTitle, String salary, String willingToTravel, String willingToRelocate,String drivingLicense, String authorisationToWork){
        //AppiumUtils.validateFieldText(employmentDetailsCurrentJobTitleInputText, jobTitle);
        //AppiumUtils.validateFieldText(employmentDetailsExpectedSalaryInputText,salary);
        AppiumUtils.validateFieldText(employmentDetailsWillingToTravelInputText, willingToTravel);
        if(willingToRelocate.equals("Yes")) {
            AppiumUtils.validateFieldText(employmentDetailsWillingToRelocateInputText, MyProfilePageData.WILLING_TO_RELOCATE_DD_TEXT);
        }else
            AppiumUtils.validateFieldText(employmentDetailsWillingToRelocateInputText, MyProfilePageData.NOT_WILLING_TO_RELOCATE_TEXT);
        if(drivingLicense.equals("Yes")) {
            AppiumUtils.validateFieldText(employmentDetailsDrivingLicenseInputText, MyProfilePageData.DRIVING_LICENSE_TEXT);
        }else
            AppiumUtils.validateFieldText(employmentDetailsDrivingLicenseInputText, MyProfilePageData.NO_DRIVING_LICENSE_TEXT);
        AppiumUtils.validateFieldText(employmentDetailsAuthorisationToWorkInUSInputText, authorisationToWork);
        AppiumUtils.isElementDisplayed(employmentDetailsSelectedJobTypeInputText);
    }
    public void validateCurrentJobTitleAutoSuggest(String jobTitle) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(currentJobTitle,jobTitle);
        AppiumUtils.validateAutoSuggest(driver, jobTitle, "5");
    }
    public void validateDesiredJobTileAutoSuggest(String desiredJobTitle) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(desiredJobTitleField,desiredJobTitle);
        AppiumUtils.validateAutoSuggest(driver, desiredJobTitle, "5");
    }
    public void editEmploymentDetailsInputFields(String jobTitle, String salary, String desiredJobTitle, String willingToTravel, String willingToRelocate,String drivingLicense, String workAuthorization){
        AppiumUtils.clearAndEnterInput(currentJobTitle,jobTitle);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(expectedSalary, salary);
        AppiumUtils.clearAndEnterInput(desiredJobTitleField, desiredJobTitle);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(willingToTravelDropDown,willingToTravel);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(willingToRelocateDropDown, willingToRelocate);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(workAuthorizationInUSDropDown, workAuthorization);
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(driversLicenseDropDown, drivingLicense);
        AppiumUtils.assertElementIsSelected(temporaryCheckBox);
    }
    public void clearAllEmploymentDetailsInputFieldsAndEnterInputsClickOnCrossIcon(String jobTitle, String desiredJobTitle, int jobType) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(currentJobTitle, jobTitle);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.clearClickAndEnterInput(desiredJobTitleField, desiredJobTitle);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.waitAndClick(jobType);
    }
    public void selectSalaryFromList(String salary) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(MyProfilePageData.EXPECTED_SALARY_TEXT, salary);
    }

    public void verifyAddDesiredJobTitleAndAddUSWorkAuthorisationLinks(){
        AppiumUtils.isElementDisplayed(addDesiredJobTitleLink);
        AppiumUtils.isElementDisplayed(addUSWorkAuthorizationLink);
    }
    public void checkPermanentJobType(){
        AppiumUtils.waitAndClick(permanentJobCheckBox);
    }

    public void selectJobType(String jobName) {
        if (MyProfilePageData.PERMANANT_JOB.equalsIgnoreCase(jobName)) {
            AppiumUtils.waitAndClick(permanentJobCheckBox);
        } else if (MyProfilePageData.TEMPORARY_JOB.equalsIgnoreCase(jobName)) {
            AppiumUtils.waitAndClick(temporaryCheckBox);
        } else if (MyProfilePageData.CONTRACT_JOB.equalsIgnoreCase(jobName)) {
            AppiumUtils.waitAndClick(contractJobCheckBox);
        } else if (MyProfilePageData.PART_TIME_JOB.equalsIgnoreCase(jobName)) {
            AppiumUtils.waitAndClick(partTimeJobCheckBox);
        } else if (MyProfilePageData.APPRENTICESHIP_JOB.equalsIgnoreCase(jobName)) {
            AppiumUtils.waitAndClick(apprenticeshipJobCheckBox);
        }
    }
    public void clickAddEducationLevelLink(){
        AppiumUtils.waitAndClick(addEducationLevelLink);
    }
    public void clickAddYearsOfExperienceLink(){
        AppiumUtils.waitAndClick(addYearsOfExperienceLink);
    }
    public void clickBackButton(){
        AppiumUtils.clickOnBackButton(driver);
    }
    public void clickPersonalDetailsEditButton(){AppiumUtils.waitAndClick(personalDetailsEditButton);}
    public void clickEmploymentDetailsEditButton(){AppiumUtils.waitAndClick(employmentDetailsEditButton);}
    public void clearAndEnterCity(String city){
        AppiumUtils.clearAndEnterInput(cityState,city);
    }
    public void clearAndEnterDesiredJobTitle(String desiredJobTitle){
        AppiumUtils.clearAndEnterInput(desiredJobTitleField,desiredJobTitle);
    }
    public void selectEducationLevel(String education){
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(educationLevelDropDown, education);
    }
    public void selectYearsOfExperience(String experience){
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(yearsOfExperienceDropDown, experience);
    }
    public void selectAuthorizationToWorkInTheUS(String authorization){
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(authorizationToWorkInTheUSDropDown, authorization);
    }

    public void validatePersonalDetailsInputValues(String firstName,String zipcode,String contactNumber){
        AppiumUtils.validateFieldText(personalDetailsNameInputText, firstName);
        AppiumUtils.isElementNotClickable(personalDetailsEmailIDInputText);
        AppiumUtils.validateFieldText(personalDetailsZipcodeInputText,zipcode);
        AppiumUtils.validateFieldText(personalDetailsContactNumberField,contactNumber);
    }
    public void clearAllPersonalDetailsInputs(){
        AppiumUtils.waitAndClick(personalDetailsFirstNameField);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.waitAndClick(personalDetailsLastNameField);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.waitAndClick(personalDetailsZipcodeField);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.waitAndClick(personalDetailsContactNumberField);
        AppiumUtils.ClickOnCrossButton(driver);
    }
    public void clearAndEditPersonalDetails(String firstName,String lastName,String zipcode,String contactNumber, String city){
        AppiumUtils.clearAndEnterInput(personalDetailsFirstNameField, firstName);
        AppiumUtils.clearAndEnterInput(personalDetailsLastNameField,lastName);
        AppiumUtils.clearAndEnterInput(personalDetailsZipcodeField, zipcode);
        AppiumUtils.clearAndEnterInput(personalDetailsContactNumberField,contactNumber);
        clearAndEnterCity(city);
    }
    public void verifyEducationalLevelDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,educationLevelDropDown,expectedValues);
    }
    public void verifyYearsOfExperienceDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,yearsOfExperienceDropDown,expectedValues);
    }
    public void validatePersonalDetailsLocation(String city){
        AppiumUtils.validateFieldText(personalDetailsLocationInputText, city);
    }
    public void clickOnCityFieldAndClickCrossIcon()
    {
        AppiumUtils.waitAndClick(cityState);
        AppiumUtils.ClickOnCrossButton(driver);
    }
    public void clickOnDesiredJobFieldAndClickCrossIcon()
    {
        AppiumUtils.waitAndClick(desiredJobTitleField);
        AppiumUtils.ClickOnCrossButton(driver);
    }

    public void validatePersonalDetailsFields(String[] invalidPersonalDetails) throws InterruptedException {
          invalidPersonalDetailFirstName = invalidPersonalDetails[0];
          invalidPersonalDetailLastName = invalidPersonalDetails[1];
          invalidPersonalDetailContactNumber = invalidPersonalDetails[2];
          invalidPersonalDetailCity = invalidPersonalDetails[3];
          AppiumUtils.clearClickAndEnterInput(personalDetailsFirstNameField,invalidPersonalDetailFirstName);
          AppiumUtils.validateFieldLength(personalDetailsFirstNameField, MyProfilePageData.FIRSTNAME_MAX_LENGTH);
          AppiumUtils.clearClickAndEnterInput(personalDetailsLastNameField,invalidPersonalDetailLastName);
          AppiumUtils.validateFieldLength(personalDetailsLastNameField, MyProfilePageData.LASTNAME_MAX_LENGTH);
          AppiumUtils.clearClickAndEnterInput(personalDetailsContactNumberField,invalidPersonalDetailContactNumber);
          AppiumUtils.validateFieldLength(personalDetailsContactNumberField, MyProfilePageData.CONTACT_NUMBER_MAX_LENGTH);
          AppiumUtils.clearClickAndEnterInput(cityState,invalidPersonalDetailCity);
          AppiumUtils.validateFieldLength(cityState, MyProfilePageData.CITY_STATE_MAX_LENGTH);
        }
    public void verifyAllJobTypesAndUpdatedInputTextInEmploymentDetails(int jobType){
        String jobName = AppiumUtils.getJobName(jobType);
        selectJobType(jobName);
        saveChanges();
        AppiumUtils.clickOnBackButton(driver);
        AppiumUtils.validatePageText(jobName);
        clickEmploymentDetailsEditButton();
    }

    public void verifyWillingToTravelDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,MyProfilePageData.WILLING_TO_TRAVEL_DD_TEXT,expectedValues);
    }
    public void verifyWillingToRelocateDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,MyProfilePageData.WILLING_TO_RELOCATE_DD_TEXT,expectedValues);
    }
    public void verifyDriversLicenseDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver,driversLicenseDropDown,expectedValues);
    }
    public void verifyAuthorizationToWorkInUSFromList(String[] expectedValues) throws InterruptedException{
        AppiumUtils.validateDropdownValues(driver,authorizationToWorkInTheUSDropDown, expectedValues);
    }
}