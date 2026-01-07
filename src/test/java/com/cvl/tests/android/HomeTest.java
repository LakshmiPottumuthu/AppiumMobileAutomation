package com.cvl.tests.android;

import com.rl.base.BaseTest;
import com.rl.pages.android.*;
import com.rl.testData.RegistrationProcessData;
import com.rl.utils.AppiumUtils;
import com.rl.utils.GesturesUtils;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import java.io.IOException;

import static com.aventstack.extentreports.model.service.util.ExceptionUtil.getStackTrace;

    public class HomeTest extends BaseTest {

        private static final Logger logger = Logger.getLogger(com.rl.tests.android.HomeTest.class);
        private HomePage homePage;
        private WebElement frameLayout;
        private boolean isFirstTest = true;
        private TermsAndConditionsPage termsAndConditionsPage;
        private PrivacyPolicyPage privacyPolicyPage;
        private HeadersAndFootersPage headersAndFootersPage;
        private CommonPage commonPage;

        @BeforeMethod
        public void setUpTest() throws IOException, InterruptedException {
            homePage = new HomePage(getDriver());
            termsAndConditionsPage = new TermsAndConditionsPage(getDriver());
            privacyPolicyPage = new PrivacyPolicyPage(getDriver());
            headersAndFootersPage = new HeadersAndFootersPage(getDriver());
            commonPage = new CommonPage(getDriver());

            // Skip launching the app for the first test method
            if (isFirstTest) {
                isFirstTest = false;  // Set to false after the first test, skipping app launch
            } else {
                // For subsequent tests, launch the app
                AppiumUtils.restartAppWithClearedData(getDriver());
                AppiumUtils.startAppActivity(getDriver());

            }
            GesturesUtils.initializeWait(getDriver());
            AppiumUtils.initializeWait(getDriver());
            // Get FrameLayout before each test
            frameLayout = AppiumUtils.getContentFrame();
            AppiumUtils.verifyFrameLayout(frameLayout);
            commonPage.clickRemindMeLaterLink();
        }

        @Test
        public void verifyHomePageLayout() throws InterruptedException {
            //Check if elements are displayed
            homePage.verifyElementsDisplayed();
        }

        @Test
        public void navigationOfElements() {
            homePage.clickLoginLink();
            homePage.clickBackLink();

            //job search with valid job title and job location
            homePage.performSearchWithFilters("Sales", "10001");
            homePage.clickHomeButton();
            //job search with valid job title and empty job location
            homePage.performSearchWithFilters("Sales", "");
            homePage.clickHomeButton();
            //job search with empty job title and job location
            homePage.performSearchWithFilters("", "");
            homePage.clickHomeButton();

        }

        @Test
        public void verifyMobileGestures() {
            //verify single tap
            homePage.verifySingleTap();
            //verify double tap
            homePage.verifyDoubleTap();
            //verify long click
            homePage.verifyLongClick();
            //verify scroll
            homePage.verifyScroll();
            //verify swipe
            homePage.verifySwipe();
            //verify pinch
            homePage.verifyPinch();
            //verify zoom
            homePage.verifyZoom();
            //verify fling
            homePage.verifyFling();
        }

        @Test
        public void validateTermsAndConditionsAndPrivacyPolicy() {
            homePage.scrollToJobTitleTextBox();
            homePage.clickTermsAndConditionsLink();
            headersAndFootersPage.verifyAppLogo();
            headersAndFootersPage.verifySearchJobsIcon();
            AppiumUtils.validatePageText(RegistrationProcessData.TERMS_CONDITIONS_PAGE_TITLE);
            AppiumUtils.validatePageText(RegistrationProcessData.TERMS_CONDITIONS_SUB_TEXT);
            termsAndConditionsPage.scrollToBottom();
            termsAndConditionsPage.clickOnCloseIcon();
            homePage.clickPrivacyPolicyLink();
            headersAndFootersPage.verifyAppLogo();
            headersAndFootersPage.verifySearchJobsIcon();
            AppiumUtils.validatePageText(RegistrationProcessData.PRIVACY_POLICY_PAGE_TITLE);
            privacyPolicyPage.scrollToBottom();
            privacyPolicyPage.clickPrivacyNoticeToCaliforniaResidents();
            privacyPolicyPage.verifyPrivacyNoticeToCaliforniaResidents();
            privacyPolicyPage.clickOnCloseIcon();
        }

        @Test
        public void validateAutoSuggestionForKeywordAndLocation() {
            homePage.checkForAutoSuggestionsAndCount("sal", "Keyword", "5");
            homePage.checkForAutoSuggestionsAndCount("new", "Location", "10");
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

