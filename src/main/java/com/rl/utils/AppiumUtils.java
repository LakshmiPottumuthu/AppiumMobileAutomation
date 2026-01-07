package com.rl.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AppiumUtils {
    private static final Logger logger = Logger.getLogger(AppiumUtils.class.getName());
    private static final String SALMAX_DROPDOWN_VALUE = "$150,000+";
    private static Map<Integer, String> jobTypes = new HashMap<>();

    private static WebDriverWait wait;

    // Method to initialize WebDriverWait - This method can be called in the test setup
    public static void initializeWait(AppiumDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    // Method to get the content frame (common to all tests)
    public static WebElement getContentFrame() throws RuntimeException {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("android:id/content")));

    }

    public static void startAppActivity(AppiumDriver driver) {
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            androidDriver.startActivity(new Activity(ConfigLoader.getAppPackage(), ConfigLoader.getAppActivity()));
        } else if (driver instanceof IOSDriver) {
            IOSDriver iosDriver = (IOSDriver) driver; // Explicit cast for IOSDriver
            iosDriver.installApp(System.getProperty("user.dir") + "/src/main/resources/output/ResumeLibraryStaging.app");
            logger.info("iOS app installed successfully!");
            iosDriver.activateApp(ConfigLoader.getAppPackage());
            logger.info("iOS app activated successfully!");
        }
    }

    public static void verifyFrameLayout(WebElement frameLayout) {
        if (frameLayout == null) {
            Assert.fail("FrameLayout not found. Test cannot proceed.");
        }
    }

    public static void clearAndEnterInput(WebElement element, String text) {
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        inputField.clear();
        inputField.sendKeys(text);
    }

    public static void clearClickAndEnterInput(WebElement element, String text) throws InterruptedException {
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        inputField.clear();
        inputField.click();
        Thread.sleep(2000);
        inputField.sendKeys(text);
    }
    public static void validateFieldText(WebElement element, String expectedText) {
        if (element == null || expectedText == null) {
            throw new IllegalArgumentException("Element or Expected Text cannot be null");
        }
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertEquals(inputField.getText(), expectedText);
    }
    public static String getAttributeValue(WebElement element,String attributeName) {
        if (element == null || attributeName == null) {
            throw new IllegalArgumentException("Element or Attribute Name cannot be null");
        }
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        return inputField.getAttribute(attributeName);
    }

    public static void validateFieldTextInvisible(WebElement element, String expectedText) {
        if (element == null || expectedText == null) {
            throw new IllegalArgumentException("Element or Expected Text cannot be null");
        }
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertNotEquals(inputField.getText(), expectedText);
    }

    public static void ClickOnCrossButton(AppiumDriver driver) {
        WebElement element = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().className(\"com.horcrux.svg.PathView\")"));
        if (element.isDisplayed()) {
            element.click();
        } else {
            logger.info("Image is not visible.");
        }
    }
    public static void assertJobTitle(WebElement element, String jobTitle){
        if (element == null ) {
            throw new IllegalArgumentException("Element cannot be null");
        }
        WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertEquals(inputField.getText(), jobTitle);
    }

    public static void waitAndClick(Object locator) {
        WebElement element = null;
        try {
            if (locator instanceof String) {
                // Handle the case where locator is a link text string
                String linkText = (String) locator;
                element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='" + linkText + "']")));
            } else if (locator instanceof By) {
                // Handle the case where locator is a By object
                element = wait.until(ExpectedConditions.visibilityOfElementLocated((By) locator));
            } else if (locator instanceof WebElement) {
                // Handle the case where locator is a By object
                element = wait.until(ExpectedConditions.visibilityOf((WebElement) locator));  // Wait for the element to be clickable
            } else {
                throw new RuntimeException("Unsupported locator type.");
            }

            if (element != null) {
                element.click();
            } else {
                throw new RuntimeException("Element not found or unsupported locator type.");
            }
        } catch (Exception e) {
            throw e;
        }

    }

    public static void validatePageText(String... expectedMessages) {
        for (String expectedMessage : expectedMessages) {
            String xpath = "//android.widget.TextView[@text=\"" + expectedMessage + "\"]";

            try {
                // Wait for the element to be visible and fetch it
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));

                // Assert the text matches the expected message
                Assert.assertEquals(element.getText(), expectedMessage);

            } catch (Exception e) {
                throw e;  // Re-throw the exception to mark the test as failed
            }
        }
    }


    public static void isElementDisplayed(WebElement element) {
        try {
            WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
            Assert.assertTrue(visibleElement.isDisplayed(), "Element found, but it is not displayed.");
        } catch (Exception e) {
            // Log and rethrow any other unexpected exceptions
            System.err.println("An unexpected error occurred while checking visibility of element: " + element);
            e.printStackTrace(); // Print stack trace for debugging
            throw e;  // Rethrow the exception
        }
    }

    public static void assertElementIsSelected(WebElement element) {
        try {
            if (element == null) {
                throw new NullPointerException("The WebElement provided is null.");
            }
            WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
            Assert.assertTrue(visibleElement.isSelected(), "Element found, but it is not selected.");
            }catch (Exception e) {
            // Log and rethrow any other unexpected exceptions
            System.err.println("An unexpected error occurred while checking visibility of element: " + element);
            e.printStackTrace(); // Print stack trace for debugging
            throw e;  // Rethrow the exception
        }
    }


    public static void isElementNotDisplayed(WebElement element) throws InterruptedException {
        try {
            Thread.sleep(3000);
            Assert.assertFalse(element.isDisplayed(), "Element is Displayed, but it dshould not displayed.");
        } catch (Exception e) {
            // Log and rethrow any other unexpected exceptions
            e.printStackTrace(); // Print stack trace for debugging
            throw e;  // Rethrow the exception
        }
    }

    public static void scrollAndValidateErrorMessages(AppiumDriver driver, String... errorMessages) {
        for (String message : errorMessages) {
            // Scroll to the error message
            GesturesUtils.scrollToElementByText(driver, message);

            // Validate the error message
            AppiumUtils.validatePageText(message);
        }
    }


    public static void installApp(AppiumDriver driver) {
        try {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            String appPath = System.getProperty("user.dir") + "/src/main/resources/output/app.apk";
            androidDriver.installApp(appPath);
        } catch (Exception e) {
            throw e;
        }
    }

    public static void removeApp(AppiumDriver driver) throws IOException {
        try {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            String appPackage;

            // Load the capabilities JSON file
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(new File("src/test/resources/capabilities.json"));

            appPackage = ConfigLoader.getAppiumServerUrl();

            // Ensure driver is AndroidDriver before proceeding
            if (androidDriver != null) {
                // Step 1: Check if app is installed
                if (androidDriver.isAppInstalled(appPackage)) {
                    try {
                        // Step 2: Remove the app
                        androidDriver.removeApp(appPackage);
                        logger.info("App uninstallation initiated.");

                        // Step 3: Wait briefly to ensure uninstallation completes
                        Thread.sleep(2000); // Wait for uninstallation to complete

                        // Step 4: Verify that the app is uninstalled
                        boolean isInstalled = androidDriver.isAppInstalled(appPackage);
                        Assert.assertFalse(isInstalled, "Test failed: App should be uninstalled but is still installed!");
                        logger.info("App successfully uninstalled.");

                    } catch (InterruptedException e) {
                        logger.log(Level.WARNING, "Thread was interrupted: {0}", e.getMessage());
                        Thread.currentThread().interrupt(); // Restore interrupted state
                    } catch (Exception e) {
                        logger.log(Level.SEVERE, "An error occurred while uninstalling the app: {0}", e.getMessage());
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to read capabilities JSON file: {0}", e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Unexpected error occurred: {0}", e.getMessage());
            e.printStackTrace();
        }
    }

    public static void scrollToTheElementAndClickOnTextFromDropdown(Object locator, String text) {
        if (locator == null || text == null || text.isEmpty()) {
            throw new IllegalArgumentException("The locator or text cannot be null or empty.");
        }

        try {
            waitAndClick(locator);
            AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"))");
            String textFromList = "//android.widget.TextView[@text='" + text + "']";
            WebElement elementByText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(textFromList)));
            elementByText.click();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void restartAppWithClearedData(AppiumDriver driver) throws IOException, InterruptedException {
        if(driver instanceof AndroidDriver) {
            ProcessBuilder processBuilder = new ProcessBuilder();
            // Command to clear app data
            String command = "adb shell pm clear " + ConfigLoader.getAppPackage();
            processBuilder.command("sh", "-c", command);
            try {
                Process process = processBuilder.start();
                // Capture and log the output of the process
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    logger.info("Output: " + line);
                }
                BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                while ((line = errorReader.readLine()) != null) {
                    logger.severe("Error: " + line);
                }
                int exitCode = process.waitFor();
                if (exitCode != 0) {
                    throw new RuntimeException("Process failed with exit code " + exitCode);
                }
                logger.info("App data cleared successfully!");
            } catch (IOException | InterruptedException e) {
                logger.severe("Error while clearing app data: " + e.getMessage());
                throw new RuntimeException("Error while clearing app data", e);
            }
        } else if (driver instanceof IOSDriver) {
            // iOS case — Remove and install app via Appium API
            IOSDriver iosDriver = (IOSDriver) driver;

            try {
                if (iosDriver.isAppInstalled(ConfigLoader.getAppPackage())) {
                    iosDriver.removeApp(ConfigLoader.getAppPackage());
                    logger.info("iOS app removed successfully!");
                }
            } catch (Exception e) {
                logger.severe("Error handling iOS app reset: " + e.getMessage());
                throw new RuntimeException("Failed to reset iOS app", e);
            }
        } else {
            throw new UnsupportedOperationException("Unsupported driver type: " + driver.getClass());
        }
    }

    /**
     * Captures a screenshot during a test execution and saves it locally with a specified name.
     *
     * @param driver   The WebDriver instance used for the test
     * @param testName The name of the test (used to uniquely identify the screenshot)
     */
    public static void captureScreenshot(WebDriver driver, String testName) {
        // Cast WebDriver to TakesScreenshot
        TakesScreenshot screenshotDriver = (TakesScreenshot) driver;

        // Capture the screenshot and store it as a file
        File screenshot = screenshotDriver.getScreenshotAs(OutputType.FILE);

        try {
            // Define the path where screenshots will be saved
            String screenshotPath = "screenshots/" + testName + "_failure.png";

            // Save the screenshot to the specified file
            FileUtils.copyFile(screenshot, new File(screenshotPath));

            System.out.println("Screenshot saved at: " + screenshotPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Checks if the element is **NOT clickable** on the page.
     *
     * @param element The XPath of the element to check.
     */
    public static boolean isElementNotClickable(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return false;
        } catch (TimeoutException e) {
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Scroll through the dropdown and validate the available options.
     *
     * @param locator        - Xpath of the dropdown element
     * @param expectedValues - Array of expected dropdown values
     */
    public static void validateDropdownValues(AppiumDriver driver, Object locator, String[] expectedValues) throws InterruptedException {
        try {
            waitAndClick(locator);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("android.widget.TextView")));

            for (String expectedValue : expectedValues) {
                boolean valueFound = false;

                List<WebElement> dropdownItems = driver.findElements(By.className("android.widget.TextView"));

                for (WebElement item : dropdownItems) {
                    if (item.getText().equals(expectedValue)) {
                        valueFound = true;
                        logger.info("Found expected value: " + expectedValue);
                        break;
                    }
                }

                while (!valueFound) {
                    GesturesUtils.scrollToElementByText(driver, expectedValue);
                    Thread.sleep(1000);

                    dropdownItems = driver.findElements(By.className("android.widget.TextView"));

                    for (WebElement item : dropdownItems) {
                        if (item.getText().equals(expectedValue)) {
                            valueFound = true;
                            logger.info("Found expected value after scrolling: " + expectedValue);
                            break;
                        }
                    }

                    if (dropdownItems.size() == 0 || valueFound) {
                        break;
                    }
                }
                if (!valueFound) {
                    logger.info("Expected value '" + expectedValue + "' not found in the dropdown after scrolling.");
                    throw new AssertionError("Value not found in the dropdown: " + expectedValue);
                }
            }

            driver.navigate().back();

        } catch (Exception e) {
            logger.info("Error validating dropdown values.");
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * @param driver - Appium driver
     * @param value  - Auto suggestion list
     * @param count  - Auto suggest count
     */
    public static void validateAutoSuggest(AppiumDriver driver, String value, String count) {
        List<WebElement> autoSuggestList;
        int actualCount;
        By autoSuggestXpath = By.xpath("//android.widget.TextView[contains(@text,\"" + value + "\")]");

        // Wait for the element to be clickable and visible
        wait.until(ExpectedConditions.elementToBeClickable(autoSuggestXpath));
        autoSuggestList = driver.findElements(autoSuggestXpath);
        actualCount = autoSuggestList.size();

        wait.until(ExpectedConditions.visibilityOfAllElements(autoSuggestList));

        // Validate the count
        Assert.assertTrue(actualCount <= Integer.parseInt(count),
                "Validation Failed: Suggestions exceed " + count + ". Actual count: " + actualCount);
        logger.info("Validation Passed: Suggestions are within the limit.");

        if (actualCount > 0) {
            WebElement firstSuggestion = autoSuggestList.get(0);  // Get the first suggestion
            firstSuggestion.click();
            logger.info("Clicked on the first suggestion.");
        } else {
            logger.info("No suggestions available to click.");
        }
    }

    public static void clickOnBackButton(AppiumDriver driver) {
        driver.navigate().back();
    }

    public static void scrollToTopOfThePage(AppiumDriver driver, String text) {
        try {
            boolean atTop = false;
            while (!atTop) {
                driver.findElement(MobileBy.AndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                                + ".scrollToBeginning(1)"
                ));
                Thread.sleep(2000);  // Sleep to let content settle
                atTop = hasScrolledToTop((AndroidDriver) driver, text);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to scroll to the top:", e);
        }
    }

    private static boolean hasScrolledToTop(AndroidDriver driver, String text) {
        try {
            WebElement topHeader = driver.findElement(MobileBy.AndroidUIAutomator(
                    "new UiSelector().text(\"" + text + "\")"
            ));
            return topHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    /**
     * @param driver        AppiumDriver instance
     * @param locator       Locator to open the dropdown
     * @param minimumValue  The minimum value as a formatted string (e.g., "$40,000")
     * @throws InterruptedException if thread is interrupted
     */
    public static void validateDropdownValuesGreaterThan(AppiumDriver driver, Object locator, String minimumValue) throws InterruptedException {
        try {
            waitAndClick(locator);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("android.view.ViewGroup")));

            int minValue = parseCurrencyValue(minimumValue);
            logger.info("Minimum value for comparison: " + minValue);

            Set<String> seenItems = new HashSet<>();
            boolean keepScrolling = true;
            boolean firstItemSkipped = false; // Flag to skip the first "Any" item

            while (keepScrolling) {
                List<WebElement> dropdownItems = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.TextView"));
                int seenCountBefore = seenItems.size();

                for (WebElement item : dropdownItems) {
                    String itemText = item.getText().trim();

                    // Skip the first "Any" item
                    if (!firstItemSkipped && "Any".equalsIgnoreCase(itemText)) {
                        firstItemSkipped = true; // Mark "Any" as skipped
                        continue;
                    }

                    // Skip if already checked or empty
                    if (itemText.isEmpty() || seenItems.contains(itemText)) continue;

                    seenItems.add(itemText);
                    int itemValue = parseCurrencyValue(itemText);

                    logger.info("Evaluating dropdown value: '" + itemText + "' → Parsed: " + itemValue);

                    if (itemValue <= minValue) {
                        throw new AssertionError("Dropdown value '" + itemText + "' (" + itemValue +
                                ") is not greater than minimum '" + minimumValue + "' (" + minValue + ")");
                    }
                }

                if (seenItems.size() == seenCountBefore) {
                    logger.info("No new items found. Reached end of dropdown.");
                    keepScrolling = false;
                } else {
                    logger.info("Scrolling to fetch more dropdown items...");
                    // Improved scroll method
                    GesturesUtils.swipeToScroll(driver); // Use swipeToScroll method
                    Thread.sleep(1000);
                }
            }

            driver.navigate().back();

        } catch (Exception e) {
            logger.severe("Error validating dropdown values greater than " + minimumValue);
            e.printStackTrace();
            throw e;
        }
    }
    /**
     * Parses a currency-formatted string (e.g., "$40,000") to an integer (e.g., 40000).
     */
    private static int parseCurrencyValue(String currencyText) {
        String numeric = currencyText.replaceAll("[^\\d]", "");
        return Integer.parseInt(numeric);
    }

    public static String getJobName(int type) {
        if (jobTypes.isEmpty()) {
            jobTypes.put(1, "Permanent");
            jobTypes.put(2, "Temporary");
            jobTypes.put(3, "Contract");
            jobTypes.put(4, "Part Time");
            jobTypes.put(5, "Apprenticeship");
        }
        if (jobTypes.get(type) == null) {
            throw new RuntimeException("JobType is not found");
        }
        return jobTypes.get(type);
    }

    /**
     *
     */
    public static void validateFieldLength(WebElement element, int maxLength) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }

        try {
            WebElement inputField = wait.until(ExpectedConditions.visibilityOf(element));
            String inputValue = inputField.getAttribute("value");
            Assert.assertEquals("Field length exceeds maximum allowed: " + maxLength, inputValue.length() <= maxLength);
        } catch (Exception e) {
            logger.info("assertion failed for field length validation");
            e.printStackTrace();
            throw e;
        }
    }
}