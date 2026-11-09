package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.ReviewPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class ReviewPO extends BasePage {
    public ReviewPO(WebDriver driver) {
        super(driver);
    }

    @Step("Enter value: {} to Thought Textarea")
    public void enterToThoughtTextare(String value) {
        waitForElementVisible(driver, ReviewPageUI.THOUGHT_TEXTAREA);
        sendKeysToElement(driver, ReviewPageUI.THOUGHT_TEXTAREA, value);
    }

    @Step("Enter value: {} to Your Review Textbox")
    public void enterToYourReviewTextbox(String value) {
        waitForElementVisible(driver, ReviewPageUI.YOUR_REVIEW_TEXTBOX);
        sendKeysToElement(driver, ReviewPageUI.YOUR_REVIEW_TEXTBOX, value);
    }

    @Step("Enter value: {} to Your Nickname Textbox")
    public void enterToYourNicknameTextbox(String value) {
        waitForElementVisible(driver, ReviewPageUI.YOUR_NICKNAME_TEXTBOX);
        sendKeysToElement(driver, ReviewPageUI.YOUR_NICKNAME_TEXTBOX, value);
    }

    @Step("Click to Submit Review Button")
    public void clickToSubmitReviewButton() {
        waitForElementVisible(driver, ReviewPageUI.SUBMIT_REVIEW_BUTTON);
        clickToElementByJS(driver, ReviewPageUI.SUBMIT_REVIEW_BUTTON);
    }

    @Step("Get a Quality error message")
    public String getQualityErrorMessage() {
        waitForElementVisible(driver, ReviewPageUI.QUALITY_ERROR_MESSAGE);
        return getElementText(driver, ReviewPageUI.QUALITY_ERROR_MESSAGE);
    }

    @Step("Get a Thought error message")
    public String getThoughtErrorMessage() {
        waitForElementVisible(driver, ReviewPageUI.THOUGHT_ERROR_MESSAGE);
        return getElementText(driver, ReviewPageUI.THOUGHT_ERROR_MESSAGE);
    }

    @Step("Get a Your Review error message")
    public String getYourReviewErrorMessage() {
        waitForElementVisible(driver, ReviewPageUI.YOUR_REVIEW_ERROR_MESSAGE);
        return getElementText(driver, ReviewPageUI.YOUR_REVIEW_ERROR_MESSAGE);
    }

    @Step("Get a Your Nickname error message")
    public String getYourNicknameErrorMessage() {
        waitForElementVisible(driver, ReviewPageUI.YOUR_NAME_ERROR_MESSAGE);
        return getElementText(driver, ReviewPageUI.YOUR_NAME_ERROR_MESSAGE);
    }

    @Step("Click on Quality Radio ")
    public void clickToQualityRadio(String rattingValue) {
        waitForElementVisible(driver, ReviewPageUI.DYNAMIC_QUALITY_RADIO_BY_VALUE, rattingValue);
        clickToElementByJS(driver, ReviewPageUI.DYNAMIC_QUALITY_RADIO_BY_VALUE, rattingValue);
    }

    @Step("Verify review is displayed by nickname ")
    public boolean isReviewDisplayedByNickname(String nickname) {
        waitForElementVisible(driver, ReviewPageUI.REVIEW_META_BY_NICKNAME, nickname);
        return isElementDisplayed(driver, ReviewPageUI.REVIEW_META_BY_NICKNAME, nickname);
    }
}
