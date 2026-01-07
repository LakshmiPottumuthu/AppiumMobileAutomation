package com.rl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.JobAlertsPageData;
import com.rl.testData.JobSearchProcessData;
import com.rl.utils.AppiumUtils;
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


public class JobSearchTest extends BaseTest {

    private static final Logger logger = Logger.getLogger(JobSearchTest.class);
    private JobSearchPage jobSearchPage;
    private HomePage homePage;
    private CommonPage commonPage;
    private JobAlertsPage jobAlertsPage;
    private WebElement frameLayout;
    private boolean isFirstTest = true;

    @BeforeMethod
    public void setUpTest() throws IOException, InterruptedException {
        jobSearchPage = new JobSearchPage(getDriver());
        homePage = new HomePage(getDriver());
        jobAlertsPage = new JobAlertsPage(getDriver());
        commonPage = new CommonPage(getDriver());
        // Skip launching the app for the first test method
        if (isFirstTest) {
            isFirstTest = false;  // Set to false after the first test, skipping app launch
        } else {
            // For subsequent tests, launch the app
            //AppiumUtils.restartAppWithClearedData(getDriver());
            //AppiumUtils.startAppActivity(getDriver());
        }
        AppiumUtils.initializeWait(getDriver());
        frameLayout = AppiumUtils.getContentFrame();
        AppiumUtils.verifyFrameLayout(frameLayout);
        commonPage.clickRemindMeLaterLink();
    }

    @Test
    public void verifyJobSearchWithKeywordLocationAndDistance() {
        homePage.performSearchWithFilters("", "");
        AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
        ExtentReportManager.logInfo("Job search with keyword and without location");
        jobSearchPage.enterKeyword(JobSearchProcessData.SALES);
        AppiumUtils.validatePageText(JobSearchProcessData.SALES + " jobs");
        ExtentReportManager.logInfo("Job search with location and keyword");
        jobSearchPage.enterLocation(JobSearchProcessData.LOCATION_10010);
        AppiumUtils.validatePageText(JobSearchProcessData.SALES + " jobs in " + JobSearchProcessData.LOCATION_10010);
        ExtentReportManager.logInfo("Job search with keyword, location and distance");
        jobSearchPage.scrollToDistance(JobSearchProcessData.DISTANCE);
        AppiumUtils.validatePageText(JobSearchProcessData.SALES + " jobs in " + JobSearchProcessData.LOCATION_10010);
    }


    @Test
    public void validateAutoSuggestionForKeywordAndLocation() {
        homePage.clickFindJobs();
        jobSearchPage.checkForAutoSuggestionsAndCount("sal", "Keyword", "5");
        jobSearchPage.checkForAutoSuggestionsAndCount("New", "Location", "10");
    }

    @Test
    public void verify20JobsPerPageAndMoreJobsAndBackToTopButton() throws InterruptedException {
        homePage.performSearchWithFilters("", "");
        AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
        jobSearchPage.verifyTotalJobsCountPerPageIs(20);
        jobSearchPage.scrollToShowJobsAndClick();
        jobSearchPage.scrollToTopOfThePage(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
        jobSearchPage.verifyTotalJobsCountPerPageIs(40);
        AppiumUtils.waitAndClick(JobSearchProcessData.BACK_TO_TOP);
        AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
    }
    @Test
    public void verifyJobSearchWithInvalidKeywordLocation(){
        homePage.clickFindJobs();
        jobSearchPage.enterKeyword(JobSearchProcessData.RANDOM_VALUE);
        AppiumUtils.validatePageText(JobSearchProcessData.SORRY_WE_COULDNT_FIND_ANY_JOBS_THAT_MATCH_YOUR_SEARCH);
        jobSearchPage.enterLocation(JobSearchProcessData.RANDOM_VALUE);
        AppiumUtils.validatePageText(JobSearchProcessData.SORRY_WE_COULDNT_FIND_ANY_JOBS_THAT_MATCH_YOUR_SEARCH);
        ExtentReportManager.logInfo("Job search with invalid keyword and location");
    }

    @Test
    public void verifyJobSortingAndFilterOptions() {
        homePage.clickFindJobs();
        ExtentReportManager.logInfo("click on find jobs button");
        jobSearchPage.clickEnhancedFilterIcon();
        ExtentReportManager.logInfo("click on filter icon");
        AppiumUtils.validatePageText(JobSearchProcessData.FILTER,JobSearchProcessData.CLEAR_ALL, JobSearchProcessData.APPLY_FILTERS);
        //jobSearchPage.selectSortingOptionsAndVerifyJobs(JobSearchProcessData.sortByFilterOptions);
        ExtentReportManager.logInfo("select sorting options");
        jobSearchPage.clickEnhancedFilterIcon();
        ExtentReportManager.logInfo("click on filter icon");
        jobSearchPage.clickCrossIconToNavigateJobSearchPage();
        ExtentReportManager.logInfo("click on cross icon");
        jobSearchPage.clickEnhancedFilterIcon();
        ExtentReportManager.logInfo("click on filter icon");
        jobSearchPage.selectPostedByDateFilterOptionAndVerifyJobs(JobSearchProcessData.sortByPostedDate);
        jobSearchPage.clickEnhancedFilterIcon();
        ExtentReportManager.logInfo("click on filter icon");
        jobSearchPage.selectJobTypeFilterOptionAndVerifyJobs(JobSearchProcessData.sortByJobType);
        jobSearchPage.selectAllFilterOptionsAndVerifyJobs(JobSearchProcessData.sortByAllFilterOptions);
        jobSearchPage.clickEnhancedFilterIcon();
        jobSearchPage.selectSalaryMinimumFromList(JobAlertsPageData.SALMIN_DROPDOWN_VALUE);
        jobSearchPage.selectSalaryMaximumFromList(JobAlertsPageData.SALMAX_DROPDOWN_VALUE);
        jobSearchPage.clickApplyFiltersButton();
        AppiumUtils.validatePageText(JobSearchProcessData.ALL_JOBS_AND_VACANCIES);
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