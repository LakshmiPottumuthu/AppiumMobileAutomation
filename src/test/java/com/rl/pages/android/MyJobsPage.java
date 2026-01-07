package com.rl.pages.android;

import com.github.javafaker.App;
import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.log4testng.Logger;

import java.time.Duration;
import java.util.List;


public class MyJobsPage {
    private static final Logger logger = Logger.getLogger(HomePage.class);

    private AppiumDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//android.view.ViewGroup[@resource-id='ux_job_card_view']/android.widget.TextView[1]")
    WebElement jobCardTitle;
    @FindBy(xpath = "//android.widget.Button[@text=\"CLOSE\"]")
    WebElement closeButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    WebElement loginButton;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_my_jobs_my_applications_tooltip_show\"]")
    WebElement applicationToolTip;
    @FindBy(xpath = "android.view.ViewGroup")
    WebElement jobViewPage;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"icon-button-container\"]")
    WebElement closeIcon;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_save_job\"]")
    WebElement saveJobIconOnJobView;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id='ux_job_card_view']/android.widget.TextView")
    List<WebElement> jobCards;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"ux_unsave_job\"]")
    WebElement unSaveJob;


    public MyJobsPage(AppiumDriver driver) {
        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void validateSavedJob() {
        String savedJobTitleText = jobCardTitle.getText();
        AppiumUtils.assertJobTitle(jobCardTitle, savedJobTitleText);
    }

    public void isCloseButtonVisibleFromPopUp() {
        AppiumUtils.isElementDisplayed(closeButton);
    }

    public void clickCloseButton() {
        AppiumUtils.waitAndClick(closeButton);
    }

    public void clickLoginButton() {
        AppiumUtils.waitAndClick(loginButton);
    }

    public void isLoginButtonVisibleFromPopUp() {
        AppiumUtils.isElementDisplayed(loginButton);
    }

    public void verifyAppliedJob() {
        String appliedJobTitleText = jobCardTitle.getText();
        AppiumUtils.assertJobTitle(jobCardTitle, appliedJobTitleText);
    }

    public void isApplicationToolTipVisible() {
        AppiumUtils.isElementDisplayed(applicationToolTip);
    }

    public void clickOnJobTitle() {
        AppiumUtils.waitAndClick(jobCardTitle);
    }

    public void validateJobViewPage() {
        AppiumUtils.isElementDisplayed(jobViewPage);
    }

    public void clickJobViewPageCloseIcon() {
        AppiumUtils.waitAndClick(closeIcon);
    }

    public void clickSavedJobIconOnJobViewPage() {
        for (WebElement jobCard : jobCards) {
            if (unSaveJob.isDisplayed()) {
                AppiumUtils.waitAndClick(saveJobIconOnJobView);
            }else {
                clickJobViewPageCloseIcon();
                AppiumUtils.waitAndClick(jobCard);
            }

        }
    }
}
