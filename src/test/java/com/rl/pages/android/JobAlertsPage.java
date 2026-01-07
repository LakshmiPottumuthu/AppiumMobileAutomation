package com.rl.pages.android;

import com.rl.testData.JobAlertsPageData;
import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.log4testng.Logger;

import java.time.Duration;

public class JobAlertsPage {
    private static final Logger logger = Logger.getLogger(JobSearchPage.class);
    private AppiumDriver driver;
    private WebDriverWait wait;


    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Create a job alert\"]")
    WebElement createAJobAlertBtn;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Create alert\"]")
    WebElement createAlertBtn;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[1]")
    WebElement keywordField;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"text-input-outlined\"])[2]")
    WebElement locationField;
    @FindBy(xpath = "//android.view.ViewGroup[contains(@content-desc,\"Distance\")]")
    WebElement distanceDropDown;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button2\"]")
    WebElement noButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    WebElement yesTurnOnButton;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Salary minimum\"]")
    WebElement salMinDropDown;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Salary maximum\"]")
    WebElement salMaxDropDown;
    @FindBy(xpath = "(//android.widget.TextView[@text='Salary min/max'])[1]/following-sibling::android.widget.TextView")
    WebElement createdAlertSalMinMax;
    @FindBy(xpath = "(//android.widget.TextView[@text='Location'])[1]/following-sibling::android.widget.TextView[1]")
    WebElement createdAlertLocation;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.resumelibrary.app.staging:id/alertTitle\"]")
    WebElement alertTitle;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"android:id/message\"]")
    WebElement alertMessage;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    WebElement okButton;
    @FindBy(xpath = "(//android.widget.Button[@resource-id=\"icon-button\"])[2]")
    WebElement deleteIcon;
    @FindBy(xpath = "(//android.widget.Button[@resource-id=\"icon-button\"])[3]")
    WebElement editIcon;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button2\"]")
    WebElement cancelButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    WebElement deleteAlertButton;
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Save changes\"]")
    WebElement saveChangesButton;
    @FindBy(xpath = "(//android.widget.Button[@resource-id=\"icon-button\"])[1]")
    WebElement searchIcon;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Any\"]")
    WebElement anyDropdownValue;

    public JobAlertsPage(AppiumDriver driver) {
        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnCreateAJobAlert() {
        AppiumUtils.waitAndClick(createAJobAlertBtn);
    }

    public void clickOnCreateAlert() {
        AppiumUtils.waitAndClick(createAlertBtn);
    }

    public void clickOnSaveChanges() {
        AppiumUtils.waitAndClick(saveChangesButton);
    }

    public void enterKeyword(String keyword) {
        AppiumUtils.clearAndEnterInput(keywordField, keyword);
    }

    public void enterLocation(String keyword) {
        AppiumUtils.clearAndEnterInput(locationField, keyword);
    }

    public void clickOnKeywordFieldCrossIconAndValidateText() {
        AppiumUtils.waitAndClick(keywordField);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(keywordField, JobAlertsPageData.JOB_TITLE_FILED_TXT);
    }

    public void clickOnLocationFieldCrossIconAndValidateText() {
        AppiumUtils.waitAndClick(locationField);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.validateFieldText(locationField, JobAlertsPageData.LOCATION_TXT);
    }

    public void verifyDistanceDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver, distanceDropDown, expectedValues);
    }

    public void verifySalMinDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver, salMinDropDown, expectedValues);
    }

    public void verifySalMaxDropDownValues(String[] expectedValues) throws InterruptedException {
        AppiumUtils.validateDropdownValues(driver, salMaxDropDown, expectedValues);
    }

    public void clickOnNo() {
        AppiumUtils.waitAndClick(noButton);
    }

    public void clickOnYesTurnOn() {
        AppiumUtils.waitAndClick(yesTurnOnButton);
    }

    public void selectDistanceFromList(String distance) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(distanceDropDown, distance);
    }

    public void selectSalaryMinimumFromList(String salMin) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(salMinDropDown, salMin);
    }

    public void selectSalaryMaximumFromList(String salMax) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(salMaxDropDown, salMax);
    }

    public void validateAlertActivationStatus(boolean isActivated) {
        String expectedValue = Boolean.toString(isActivated); // "true" or "false"
        String actualValue = AppiumUtils.getAttributeValue(driver.findElement(
                        By.xpath("//*[@text='" + JobAlertsPageData.KEYWORD + "']/following-sibling::android.widget.Switch")),
                "checked");

        Assert.assertEquals(actualValue, expectedValue,
                "Alert activation status mismatch: expected " + expectedValue + " but was " + actualValue);
    }

    public void clickOnAlertToggle() {
        WebElement element = driver.findElement(By.xpath("//*[@text='" + JobAlertsPageData.KEYWORD + "']/following-sibling::android.widget.Switch"));
        AppiumUtils.waitAndClick(element);

    }

    public void validateRegisteredCandidateSalMinMax(String salary) {
        AppiumUtils.validateFieldText(createdAlertSalMinMax, salary);
    }

    public void validateRegisteredCandidateLocation(String zipCode) {
        AppiumUtils.validateFieldText(createdAlertLocation, zipCode + " (35 Miles)");
    }

    public void validateAlertAlreadyExistsText(String alertAlreadyExistsTxt, String alertAlreadyExistsMessageTxt) {
        AppiumUtils.validateFieldText(alertTitle, alertAlreadyExistsTxt);
        AppiumUtils.validateFieldText(alertMessage, alertAlreadyExistsMessageTxt);
    }

    public void clickOnOKButton() {
        AppiumUtils.waitAndClick(okButton);
    }

    public void validateSalMinMax(String salMin, String salMax) {
        AppiumUtils.validateFieldText(createdAlertSalMinMax, salMin + " - " + salMax);
    }

    public void validateLocation(String location, String distanceDropDownValue) {
        if (distanceDropDownValue == null || distanceDropDownValue.trim().isEmpty()) {
            distanceDropDownValue = JobAlertsPageData.DEFAULT_DISTANCE_DROPDOWN_VALUE;
        }
        String[] parts = distanceDropDownValue.split(" ");
        String distance = parts[2] + " " + parts[3];

        AppiumUtils.validateFieldText(createdAlertLocation, location + " (" + distance + ")");
    }

    public void clickOnDeleteIcon() {
        AppiumUtils.waitAndClick(deleteIcon);
    }

    public void clickOnCancel() {
        AppiumUtils.waitAndClick(cancelButton);
    }

    public void clickOnDeleteAlert() {
        AppiumUtils.waitAndClick(deleteAlertButton);
    }

    public void clickOnEditIcon() {
        AppiumUtils.waitAndClick(editIcon);
    }

    public void validateDeleteAlertPopUpText(String deleteAlertTxt, String deleteAlertMessageTxt) {
        AppiumUtils.validateFieldText(alertTitle, deleteAlertTxt);
        AppiumUtils.validateFieldText(alertMessage, deleteAlertMessageTxt);
    }

    public void clickOnKeywordFieldAndClickCrossIcon() {
        AppiumUtils.waitAndClick(keywordField);
        AppiumUtils.ClickOnCrossButton(driver);
    }

    public void clickOnLocationFieldAndClickCrossIcon() {
        AppiumUtils.waitAndClick(locationField);
        AppiumUtils.ClickOnCrossButton(driver);
    }
    public void clickSearchIcon(){
        AppiumUtils.waitAndClick(searchIcon);
    }

    public void assertSalaryMaxGreaterThanMin(String salMin) throws InterruptedException {
        AppiumUtils.validateDropdownValuesGreaterThan(driver, salMaxDropDown, salMin);
    }

    public void assertSalaryMaxAsAny(String salMax) {
        AppiumUtils.isElementDisplayed(anyDropdownValue);
    }

}
