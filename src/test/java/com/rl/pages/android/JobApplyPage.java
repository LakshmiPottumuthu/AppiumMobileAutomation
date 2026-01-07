package com.rl.pages.android;

import com.rl.testData.JobApplyPageData;
import com.rl.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JobApplyPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public JobApplyPage(AppiumDriver driver){
        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//android.widget.Button[@resource-id\"ux_apply_cover_letter_show\"]")
    WebElement coverLetterShowBtn;
    @FindBy(xpath = "//android.widget.Button[@resource-id\"ux_apply_cover_letter_hide\"]")
    WebElement coverLetterHideBtn;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"text-input-outlined\"]")
    WebElement coverLetterShowText;
    @FindBy(xpath = " //android.view.ViewGroup[@content-desc=\"Save cover letter\"]")
    WebElement saveCoverLetterBtn;



    public void clickCoverLetterShowBtn() {
        AppiumUtils.waitAndClick(coverLetterShowBtn);
    }

    public void isCoverLetterTextVisible(){
        AppiumUtils.isElementDisplayed(coverLetterShowText);
    }
    public void clickSaveCoverLetterButton(){
        AppiumUtils.waitAndClick(saveCoverLetterBtn);
    }

    public void validateCoverLetterSectionIsEmpty() {
        AppiumUtils.validateFieldText(coverLetterShowText,"");
    }
    public void validateEditCoverLetter(){
        AppiumUtils.clearAndEnterInput(coverLetterShowText, JobApplyPageData.COVER_LETTER_TXT);
    }
    public void validateSaveCoverLetterButton(){
        AppiumUtils.isElementNotClickable(saveCoverLetterBtn);
    }
}
