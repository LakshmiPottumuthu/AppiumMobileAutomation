package com.rl.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // Make the report path configurable via system property or default value
    private static final String REPORT_PATH = System.getProperty("report.path", "test-output/ExtentReport.html");

    /**
     * Initializes the ExtentReports instance and attaches the reporter.
     * This method is invoked only once to set up the report.
     */
    public static void init() {
        if (extent == null) {
            // Delete existing report if exists
            File reportFile = new File(REPORT_PATH);
            if (reportFile.exists()) {
                reportFile.delete();  // Delete the existing report
            }

            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(REPORT_PATH);
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
        }
    }

    /**
     * Creates a new test with the given name and associates it with the current thread.
     * @param testName The name of the test case
     */
    public static void createTest(String testName) {
        if (extent == null) {
            init();
        }
        ExtentTest newTest = extent.createTest(testName);
        test.set(newTest);  // Store the test in ThreadLocal for parallel execution
    }

    /**
     * Returns the current thread's specific ExtentTest instance.
     * This should be called after calling createTest() to log information.
     *
     * @return The current thread's ExtentTest instance
     */
    public static ExtentTest getTest() {
        if (test.get() == null) {
            throw new IllegalStateException("ExtentTest is not initialized. Please call createTest() first.");
        }
        return test.get();  // Return the thread-specific ExtentTest instance
    }

    /**
     * Logs an informational message to the current test.
     * If the ExtentTest is not initialized, it catches the IllegalStateException and logs an error.
     *
     * @param message The information message to be logged
     */
    public static void logInfo(String message) {
        try {
            getTest().info(message);  // Log informational message
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Flushes the report, saving the current test data to the report file.
     * This should be called after all tests have completed.
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();  // Write the report to the disk
        }
    }

}
