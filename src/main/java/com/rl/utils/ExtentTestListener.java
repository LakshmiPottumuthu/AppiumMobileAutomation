package com.rl.utils;

import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    /**
     * This method is triggered when a test starts.
     * It initializes the ExtentReportManager and creates a new test in the report with the test name.
     *
     * @param result The ITestResult object that contains details about the test.
     */
    @Override
    public void onTestStart(ITestResult result) {
        // Ensure that the ExtentReportManager is initialized
        ExtentReportManager.init();

        // Creating a new test with the name of the test method
        ExtentReportManager.createTest(result.getMethod().getMethodName());
    }
    /**
     * This method is triggered when a test succeeds.
     * It logs the success status in the Extent report.
     *
     * @param result The ITestResult object containing test details.
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        // Logging test pass
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed");
    }

    /**
     * This method is triggered when a test fails.
     * It logs the failure message and stack trace in the Extent report.
     *
     * @param result The ITestResult object containing test failure details.
     */
    @Override
    public void onTestFailure(ITestResult result) {
        // Capture the full exception and stack trace on test failure
        Throwable throwable = result.getThrowable();
        String failureMessage = "Test Failed: " + throwable.getMessage();

        // Log failure message with stack trace
        ExtentReportManager.getTest().log(Status.FAIL, failureMessage);
    }

    /**
     * This method is triggered when a test is skipped.
     * It logs the skip status in the Extent report.
     *
     * @param result The ITestResult object containing test skip details.
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        // Log skipped test with message
        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getThrowable().getMessage());
        } else {
            System.err.println("ExtentTest is null. Could not log skip.");
        }
    }

    /**
     * This method is triggered when the test suite finishes.
     * It flushes the report to persist all test results.
     *
     * @param context The ITestContext object containing test suite details.
     */

    @Override
    public void onFinish(ITestContext context) {
        // Flush the report after all tests are finished
        ExtentReportManager.flushReport();
    }

    /**
     * This method is triggered when the test suite starts.
     * It logs the test suite start in the console.
     *
     * @param context The ITestContext object containing the suite details.
     */

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite started: " + context.getName());
    }

    /**
     * This method is triggered when a test fails but is within the success percentage.
     * It logs a warning in the Extent report.
     *
     * @param result The ITestResult object containing test failure details.
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ExtentReportManager.getTest().log(Status.WARNING, "Test failed but within success percentage: " + result.getMethod().getMethodName());
    }

}
