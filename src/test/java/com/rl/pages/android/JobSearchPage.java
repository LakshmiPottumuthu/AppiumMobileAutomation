package com.rl.pages.android;

import com.rl.testData.JobAlertsPageData;
import com.rl.testData.JobSearchProcessData;
import com.rl.testData.MyProfilePageData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.GesturesUtils;
import com.rl.testData.JobAlertsPageData;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.log4testng.Logger;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class JobSearchPage {
    private static final Logger logger = Logger.getLogger(JobSearchPage.class);
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(JobSearchPage.class);
    private AppiumDriver driver;
    private WebDriverWait wait;


    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"text-input-outlined\"]")
    WebElement inputField;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_search_keyword\"]")
    WebElement keywordField;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_search_keyword\"]/android.widget.TextView")
    WebElement keywordFieldText;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"button-text\"]")
    WebElement findJobsBtn;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_search_location\"]")
    WebElement zipCode;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_search_location\"]/android.widget.TextView")
    WebElement zipCodeText;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"35 miles\"]")
    WebElement distance;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"button-text\" and @text=\"Show more jobs\"]")
    WebElement showMoreJobs;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_search_job_card_apply_now-container\"]")
    List<WebElement> applyNowBtn;
    @FindBy(xpath = "//*[contains(@text, 'Apply Now')]\")")
    WebElement applyNowButton;
    @FindBy(xpath = "//*[contains(@text, 'Apply now')]")
    WebElement applyNowText;
    @FindBy(xpath = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.TextView[1]")
    WebElement jobSearchPageText;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Login\"]/following-sibling::android.widget.TextView[1]")
    WebElement jobBannerText;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id='ux_search_job_card_view'][1]/android.widget.TextView[1]")
    WebElement jobTitle;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id='ux_search_job_card_view'][1]/android.widget.TextView[3]")
    WebElement jobLocation;
    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[17]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[3]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView/com.horcrux.svg.PathView")
    WebElement enhancedFilterIcon;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"ux_job_card_view\"]/android.widget.TextView[2]")
    WebElement jobPostedByDateText;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"icon-button\"]")
    WebElement crossIcon;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"minimum\"]")
    WebElement salMinDropDown;
    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"maximum\"]")
    WebElement salMaxDropDown;
    @FindBy(xpath = "(//android.widget.Button[@resource-id=\"ux_save_job\"])[1]")
    WebElement saveJobIcon;

    public JobSearchPage(AppiumDriver driver) {
        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnKeywordField() {
        AppiumUtils.waitAndClick(keywordField);
    }

    public void enterKeyword(String keyword) {
        clickOnKeywordField();
        AppiumUtils.clearAndEnterInput(inputField, keyword);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.clearAndEnterInput(inputField, keyword);
        clickOnFindJobsBtn();
    }

    public void clickOnFindJobsBtn() {
        AppiumUtils.waitAndClick(findJobsBtn);
    }

    public void clickOnLocationField() {
        AppiumUtils.waitAndClick(zipCodeText);
    }

    public void enterLocation(String location) {
        clickOnLocationField();
        AppiumUtils.clearAndEnterInput(inputField, location);
        AppiumUtils.ClickOnCrossButton(driver);
        AppiumUtils.clearAndEnterInput(inputField, location);
        clickOnFindJobsBtn();
    }

    public void clickOnDistance() {
        AppiumUtils.waitAndClick(distance);
    }

    public void clickOnJobTitleFieldAndEnterText(String jobTitle) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(keywordField, jobTitle);
    }


    public void clickOnLocationFieldAndEnterText(String jobLocation) throws InterruptedException {
        AppiumUtils.clearClickAndEnterInput(zipCode, jobLocation);
    }
    public void clickSavedJobIcon(){
        AppiumUtils.waitAndClick(saveJobIcon);
    }

    public void scrollToDistance(String targetValueStr) {
        clickOnDistance();
        double targetValue = 0.0;

        try {
            // Extract numeric value from string (e.g., "100 miles" → 100.0)
            targetValue = Double.parseDouble(targetValueStr.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid target value format: " + targetValueStr, e);
        }
        // Wait until the SeekBar element is present in the DOM
        WebElement seekBar = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("android.widget.SeekBar")));

        // Get SeekBar dimensions
        int startX = seekBar.getLocation().getX();
        int endX = startX + seekBar.getSize().getWidth();
        int yAxis = seekBar.getLocation().getY() + (seekBar.getSize().getHeight() / 2); // Center Y position

        // Define SeekBar range (2 to 250 miles)
        double minValue = 2.0;
        double maxValue = 250.0;

        // Convert target miles to percentage position
        double percentage = (targetValue - minValue) / (maxValue - minValue);
        int moveToX = startX + (int) ((endX - startX) * percentage);

        // Perform Touch Action to move the SeekBar
        TouchAction action = new TouchAction((PerformsTouchActions) driver);
        action.press(PointOption.point(startX, yAxis))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500))) // Small delay
                .moveTo(PointOption.point(moveToX, yAxis))
                .release()
                .perform();
        clickOnFindJobsBtn();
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
        }
    }

    public int getTotalJobsCountOnPage()
    {
        // List to store all the "Apply Now" buttons we find
        List<WebElement> allApplyNowButtons = new ArrayList<>(applyNowBtn); // Initial "Apply Now" buttons from the page
        logger.info("Initial 'Apply Now' button count: " + allApplyNowButtons.size());
        // Keep scrolling and collecting elements until all the buttons are loaded
        boolean elementsLoaded = true;
        while (elementsLoaded) {
            // Scroll to load more "Apply Now" buttons
            GesturesUtils.scrollForwardToElement(driver, applyNowText);

            // Wait for new buttons to load after scrolling
            try {
                wait.until(ExpectedConditions.visibilityOfAllElements(applyNowBtn));
            } catch (TimeoutException e) {
              logger.info("Timeout: No new 'Apply Now' buttons were loaded.");
                break;  // Stop if no new elements are loaded
           }

            // Refresh the list of "Apply Now" buttons after scrolling
            List<WebElement> newApplyNowButtons = applyNowBtn; // Use the already initialized @FindBy locator

            // Check if any new buttons were found after scrolling
            boolean newElementsFound = false;
            for (WebElement newButton : newApplyNowButtons) {
                if (!allApplyNowButtons.contains(newButton)) {
                    allApplyNowButtons.add(newButton);
                    newElementsFound = true;
                }
            }

            // If no new elements were found, stop scrolling
            if (!newElementsFound) {
                elementsLoaded = false;
            }

            // Log the current count of "Apply Now" buttons
            logger.info("Updated 'Apply Now' button count: " + allApplyNowButtons.size());
        }
        return allApplyNowButtons.size();
    }
    public void verifyTotalJobsCountPerPageIs(int expectedJobsCount) {
        int totalApplyNowButtons = getTotalJobsCountOnPage();
        logger.info("Total 'Apply Now' buttons found: " + totalApplyNowButtons);

//        List<WebElement> jobs = driver.findElements(MobileBy.AndroidUIAutomator(
//                "new UiSelector().className(\"android.widget.TextView\").textContains(\"Apply Now\")"));
//        int totalApplyNowButtons = jobs.size();

        // Assert that the total number of "Apply Now" buttons is as expected
        Assert.assertEquals(totalApplyNowButtons, expectedJobsCount,
                "Test failed! Expected " + expectedJobsCount + " 'Apply Now' buttons, but found " + totalApplyNowButtons + ".");
    }

    public void scrollToShowJobsAndClick() {
        GesturesUtils.scrollToElementByText(driver, JobSearchProcessData.SHOW_MORE_JOBS);
        AppiumUtils.waitAndClick(showMoreJobs);
    }

    public void scrollToTopOfThePage(String text) {
        AppiumUtils.scrollToTopOfThePage(driver, text);
    }

    public void clickOnJobCardTitleAndApplyNow(String title) throws InterruptedException {
        List<WebElement> jobs = driver.findElements(MobileBy.AndroidUIAutomator(
                "new UiSelector().className(\"android.widget.TextView\").textContains(\"" + title + "\")"));
          logger.info("jobs"+jobs.size());
        if(jobs.size()>0)
        {
            for(int i =2;i<=jobs.size();i++)
            {

                AppiumUtils.waitAndClick(jobs.get(i));
                Thread.sleep(3000);
                if(applyNowText.isDisplayed())
                {
                    AppiumUtils.waitAndClick(applyNowText);
                    break;
                } else{
                    logger.info("Unable to find job:" +title);
                }


            }

        }
    }
    public void validateJobBanner(){
        AppiumUtils.validateFieldText(jobBannerText, "You are nearly there, register to continue applying for" +jobTitle+ "in" +jobLocation);
    }

    public void assertJobSearchPageInputs(String keyword, String location) {
        AppiumUtils.validateFieldText(keywordFieldText,keyword);
        AppiumUtils.validateFieldText(zipCodeText,location);
        AppiumUtils.validatePageText(JobAlertsPageData.KEYWORD + " jobs in " + JobAlertsPageData.LOCATION);
    }
    public void clickApplyNowButton(){
        AppiumUtils.waitAndClick(applyNowButton);
    }
    public void clickEnhancedFilterIcon(){AppiumUtils.waitAndClick(enhancedFilterIcon);}
    public void selectSortingOptionsAndVerifyJobs(String[] values) {
        for (String value : values) {
            AppiumUtils.waitAndClick(value);
            AppiumUtils.waitAndClick(JobSearchProcessData.APPLY_FILTERS);
            AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
            clickEnhancedFilterIcon();
        }
    }
    public void selectPostedByDateFilterOptionAndVerifyJobs(String[] values){
        GesturesUtils.scrollToElementByText(driver, JobSearchProcessData.POSTED);
        for (String value : values) {
            AppiumUtils.waitAndClick(value);
            AppiumUtils.waitAndClick(JobSearchProcessData.APPLY_FILTERS);
            AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
            //verifyJobCardDetailsDate();
            clickEnhancedFilterIcon();
          }
        }
        public void selectJobTypeFilterOptionAndVerifyJobs(String[] values) {
            for (String value : values) {
                AppiumUtils.waitAndClick(value);
                AppiumUtils.waitAndClick(JobSearchProcessData.APPLY_FILTERS);
                AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
                verifyJobCardDetailsBasedOnFilterOptions(value);
            }
        }

        public void clickCrossIconToNavigateJobSearchPage(){
        AppiumUtils.waitAndClick(crossIcon);
        }
        public void verifyJobCardDetailsBasedOnFilterOptions(String filterOption) {
        List<WebElement> jobs = driver.findElements(
                By.xpath("//android.view.ViewGroup[@resource-id='ux_job_card_view']")
        );
        logger.info("Jobs found: " + jobs.size());

        if (jobs.size() > 0) {
            for (int i = 0; i < jobs.size(); i++) {
                WebElement jobCard = jobs.get(i);
                String jobCardDetails = jobCard.getText();
                logger.info("Job card " + (i + 1) + " details: " + jobCardDetails);

                try {
                    Assert.assertEquals(jobCardDetails, filterOption,
                            "Job card details did not match filter option: " + filterOption);

                } catch (Exception e) {
                    logger.error("Exception while verifying job cards for filter option: " + filterOption, e);
                }
            }
        }
    }

    public void selectAllFilterOptionsAndVerifyJobs(String[]values){
        for (String value : values) {
            AppiumUtils.waitAndClick(value);
            AppiumUtils.waitAndClick(JobSearchProcessData.APPLY_FILTERS);
            AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
            verifyErrorMessageForNoJobsFound();
        }
    }
    public void verifyErrorMessageForNoJobsFound(){
        AppiumUtils.validatePageText(JobSearchProcessData.SORRY_WE_COULDNT_FIND_ANY_JOBS_THAT_MATCH_YOUR_SEARCH);
    }
    public void clickApplyFiltersButton(){
        AppiumUtils.waitAndClick(JobSearchProcessData.APPLY_FILTERS);
    }
    public void selectSalaryMinimumFromList(String salMin) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(salMinDropDown, salMin);
    }

    public void selectSalaryMaximumFromList(String salMax) {
        AppiumUtils.scrollToTheElementAndClickOnTextFromDropdown(salMaxDropDown, salMax);
    }
}

