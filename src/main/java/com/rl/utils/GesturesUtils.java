package com.rl.utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.HashMap;

public class GesturesUtils {
    private static WebDriverWait wait;
    public static final double PINCH_PERCENT = 0.8;
    public static final double SWIPE_PERCENT = 0.8;
    public static final double SCROLL_PERCENT = 1.0;
    public static final String SWIPE_DIRECTION = "left";
    public static final String SCROLL_DIRECTION = "down";
    public static final int SPEED = 2000;
    public static final int SWIPE_LEFT = 100;
    public static final int SWIPE_TOP = 100;
    public static final int SWIPE_WIDTH = 200;
    public static final int SWIPE_HEIGHT = 200;
    public static final int DURATION = 200;

    public static void initializeWait(AppiumDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * @param driver Appium driver
     */
    public static void swipe(AppiumDriver driver) {
        performGesture(driver, "mobile: swipeGesture", ImmutableMap.of(
                "left", SWIPE_LEFT, "top", SWIPE_TOP, "width", SWIPE_WIDTH, "height", SWIPE_HEIGHT,
                "direction", SWIPE_DIRECTION,
                "percent", SWIPE_PERCENT
        ));
    }

    /**
     * @param element locator
     */
    public static void scroll(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: scrollGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", SCROLL_DIRECTION,
                "percent", SCROLL_PERCENT
        ));
    }

    /**
     * @param element locator
     */
    public static void doubleTap(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: doubleClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId()
        ));
    }

    /**
     * @param element locator
     */
    public static void longClick(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "duration", DURATION
        ));
    }

    public static void singleTap(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: clickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId()
        ));
    }

    /**
     * @param element locator
     */
    public static void pinch(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: pinchOpenGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "percent", PINCH_PERCENT
        ));
    }

    /**
     * @param element locator
     */
    public static void zoom(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: pinchCloseGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "percent", PINCH_PERCENT
        ));
    }

    /**
     * @param element locator
     */
    public static void fling(AppiumDriver driver, WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        performGesture(driver, "mobile: flingGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", "down",
                "speed", SPEED
        ));
    }

    /**
     * @param driver Appium driver
     */
    public static void scrollToElementByText(AppiumDriver driver, String text) {
        if (driver instanceof AndroidDriver) {
            try {
                driver.findElement(MobileBy.AndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                                + ".scrollIntoView(new UiSelector().textContains(\"" + text + "\").instance(0))"
                ));
            } catch (Exception e) {
                throw new RuntimeException("Failed to perform scroll on Android:", e);
            }
        } else if (driver instanceof IOSDriver) {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                HashMap<String, Object> scrollObject = new HashMap<>();
                scrollObject.put("predicateString", "label CONTAINS '" + text + "'");
                scrollObject.put("toVisible", true);
                js.executeScript("mobile: scroll", scrollObject);
                Thread.sleep(2000);
            } catch (Exception e) {
                throw new RuntimeException("Failed to perform scroll on iOS:", e);
            }
        }
    }

    public static void scrollForwardToElement(AppiumDriver driver, WebElement ele) {
        try {
            // Scroll until the element with the specific text is found
            driver.findElement(MobileBy.AndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                            + ".scrollForward()"
            ));

            // Wait for the next set of jobs to load
            wait.until(ExpectedConditions.visibilityOf(ele));  // Directly wait for the WebElement to be visible
        } catch (Exception e) {
            throw new RuntimeException("Failed to perform scroll:", e);
        }
    }
    /**
     * Swipe down the screen to scroll and load more items.
     */
    static void swipeToScroll(AppiumDriver driver) {
        try {
            Dimension screenSize = driver.manage().window().getSize();
            int startX = screenSize.width / 2;
            int startY = (int) (screenSize.height * 0.8); // Start 80% from top
            int endY = (int) (screenSize.height * 0.2); // End 20% from top

            // Perform swipe gesture
            new TouchAction((PerformsTouchActions) driver)
                    .press(PointOption.point(startX, startY))
                    .moveTo(PointOption.point(startX, endY))
                    .release()
                    .perform();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    /**
     * @param gestureScript type of gesture
     */
    private static void performGesture(AppiumDriver driver, String gestureScript, ImmutableMap<String, Object> parameters) {
        try {
            ((JavascriptExecutor) driver).executeScript(gestureScript, parameters);
        } catch (Exception exception) {
            throw new RuntimeException("Failed to perform gesture: " + gestureScript, exception);
        }
    }

}
