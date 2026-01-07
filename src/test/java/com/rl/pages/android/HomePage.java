
package com.rl.pages.android;

import com.rl.testData.CommonPageData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.GesturesUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.log4testng.Logger;
import java.time.Duration;


public class HomePage {
    private static final Logger logger = Logger.getLogger(HomePage.class);

    private AppiumDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"Profile_tab_label\"]")
    WebElement profileButton;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"AccountTab_tab_label\"]")
    WebElement accountButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"AlertsTab_tab_label\"]")
    @iOSXCUITFindBy(xpath = "/XCUIElementTypeOther[@name=\"ux_navigation_alerts\"]")
    WebElement alertsButton;
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_navigation_my_jobs\"]")
    @iOSXCUITFindBy(xpath= "//XCUIElementTypeStaticText[@name=\"MyJobsTab_tab_label\"]")
    WebElement myJobsButton;
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_home_login\"]")
    @iOSXCUITFindBy(xpath =  "//XCUIElementTypeOther[@name='ux_home_login']")
    //@iOSXCUITFindBy(accessibility="ux_home_login")
    WebElement loginLink;
    @FindBy(xpath = "//android.widget.ScrollView[@resource-id=\"HomeScreen\"]/android.view.ViewGroup/android.view.ViewGroup[1]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.PathView[4]")
    WebElement appLogo;
    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc=\"Job Title\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"ux_home_keyword\"]")
    WebElement jobTitleTextBox;
    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc=\"Location\"]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeTextField[@name=\"ux_home_location\"]")
    WebElement jobLocationTextBox;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"ux_home_find_jobs-text\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ux_home_find_jobs\"]")
    WebElement findJobsButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"HomeTab_tab_label\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name=\"ux_navigation_home\"]")
    WebElement homeButton;
    @FindBy(xpath = "//android.widget.TextView[@text=\"City/Zip Code\"]")
    WebElement cityZipCode;
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Register now\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ux_home_register\"]")
    WebElement registerNowButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Privacy Policy\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"ux_general_privacy_policy\"]")
    WebElement privacyPolicyLink;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Terms & Conditions\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"ux_general_terms_and_conditions\"]")
    WebElement termsAndConditionsLink;
    @AndroidFindBy(xpath = "//android.widget.button[@resource-id=\"ux_login_back\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ux_login_back\"]")
    WebElement backLink;
    // Constructor
    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void verifyElementsDisplayed() throws InterruptedException {
        //AppiumUtils.isElementDisplayed(appLogo);
        AppiumUtils.isElementDisplayed(jobTitleTextBox);
        AppiumUtils.isElementDisplayed(jobLocationTextBox);
        AppiumUtils.isElementDisplayed(findJobsButton);
        AppiumUtils.isElementDisplayed(loginLink);
        AppiumUtils.isElementDisplayed(homeButton);
        AppiumUtils.isElementDisplayed(accountButton);
        AppiumUtils.isElementDisplayed(myJobsButton);
        //AppiumUtils.isElementDisplayed(alertsButton);
    }

    public void clickLoginLink() {
        AppiumUtils.waitAndClick(loginLink);
    }

    public void clickBackLink() {
        AppiumUtils.waitAndClick(backLink);
    }

    public void enterJobTitle(String jobTitle) {
        AppiumUtils.clearAndEnterInput(jobTitleTextBox, jobTitle);
    }

    public void clickOnJobTitleFieldAndEnterText(String jobTitle) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(jobTitleTextBox, jobTitle);
    }

    public void enterJobLocation(String jobLocation) {
        AppiumUtils.clearAndEnterInput(jobLocationTextBox, jobLocation);
    }

    public void clickOnLocationFieldAndEnterText(String jobLocation) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(jobLocationTextBox, jobLocation);
    }

    public void clickFindJobs() {
        AppiumUtils.waitAndClick(findJobsButton);
    }

    public void clickHomeButton() {
        AppiumUtils.waitAndClick(homeButton);

    }
    public void clickMyJobsButton(){
        AppiumUtils.waitAndClick(myJobsButton);
    }

    public void performSearchWithFilters(String jobTitle, String jobLocation) {
        enterJobTitle(jobTitle);
        enterJobLocation(jobLocation);
        clickFindJobs();
    }

    public void verifySingleTap() {
        GesturesUtils.singleTap(driver, homeButton);
        AppiumUtils.validatePageText("Account");
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.singleTap(driver, findJobsButton);
        AppiumUtils.isElementDisplayed(cityZipCode);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.singleTap(driver, jobTitleTextBox);
        GesturesUtils.singleTap(driver, jobLocationTextBox);
    }

    public void verifyDoubleTap() {
        GesturesUtils.doubleTap(driver, homeButton);
        AppiumUtils.validatePageText("Account");
        GesturesUtils.doubleTap(driver, homeButton);
        GesturesUtils.doubleTap(driver, findJobsButton);
        AppiumUtils.isElementDisplayed(cityZipCode);
        GesturesUtils.doubleTap(driver, homeButton);
        GesturesUtils.doubleTap(driver, jobTitleTextBox);
        GesturesUtils.doubleTap(driver, jobLocationTextBox);
    }

    public void verifyLongClick() {

        GesturesUtils.longClick(driver, homeButton);
        AppiumUtils.validatePageText("Account");
        GesturesUtils.doubleTap(driver, homeButton);
        GesturesUtils.doubleTap(driver, findJobsButton);
        AppiumUtils.isElementDisplayed(cityZipCode);
        GesturesUtils.doubleTap(driver, homeButton);
        GesturesUtils.longClick(driver, jobTitleTextBox);
        GesturesUtils.longClick(driver, jobLocationTextBox);
        GesturesUtils.longClick(driver, findJobsButton);
    }

    public void verifyPinch() {
        GesturesUtils.pinch(driver, homeButton);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.pinch(driver, findJobsButton);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.doubleTap(driver, jobTitleTextBox);
        GesturesUtils.pinch(driver, jobLocationTextBox);
    }

    public void verifyZoom() {
        GesturesUtils.zoom(driver, homeButton);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.zoom(driver, findJobsButton);
        GesturesUtils.doubleTap(driver, jobTitleTextBox);
        GesturesUtils.zoom(driver, jobLocationTextBox);
    }

    public void verifySwipe() {
        GesturesUtils.swipe(driver);
    }

    public void verifyScroll() {
        GesturesUtils.scroll(driver, homeButton);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.scroll(driver, findJobsButton);
        GesturesUtils.scroll(driver, jobTitleTextBox);
        GesturesUtils.scroll(driver, jobLocationTextBox);
    }

    public void verifyFling() {
        GesturesUtils.fling(driver, homeButton);
        GesturesUtils.singleTap(driver, homeButton);
        GesturesUtils.fling(driver, findJobsButton);
        GesturesUtils.fling(driver, jobTitleTextBox);
        GesturesUtils.fling(driver, jobLocationTextBox);
    }

    public void clickRegisterNow() {
        AppiumUtils.waitAndClick(registerNowButton);
    }

    public void scrollToJobTitleTextBox() {
        GesturesUtils.scroll(driver, jobTitleTextBox);
    }

    public void clickTermsAndConditionsLink() {
       AppiumUtils.waitAndClick(termsAndConditionsLink);
    }

    public void clickPrivacyPolicyLink() {
        AppiumUtils.waitAndClick(privacyPolicyLink);
    }

    public void verifyLoginLinkShouldNotVisible() throws InterruptedException {
        AppiumUtils.isElementNotDisplayed(loginLink);
    }
    public void verifyRegisterNowShouldNotVisible() throws InterruptedException {

        AppiumUtils.isElementNotDisplayed(registerNowButton);
    }
    public void clickAccountButton(){
        AppiumUtils.waitAndClick(accountButton);
    }

    public void checkForAutoSuggestionsAndCount(String value, String fieldValue, String count) {
        try {
            if (fieldValue.equals("Keyword")) {
                clickOnJobTitleFieldAndEnterText(value);
            } else if (fieldValue.equals("Location")) {
                clickOnLocationFieldAndEnterText(value);
            }
            AppiumUtils.validateAutoSuggest(driver, value, count);

        } catch (Exception e) {
            logger.error("Exception occurred while validating suggestions count: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}