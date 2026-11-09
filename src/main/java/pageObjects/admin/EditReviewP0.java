package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.AllReviewsPageUI;
import interfaces.admin.EditReviewPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class EditReviewP0 extends BasePage {
    public EditReviewP0(WebDriver driver){
        super(driver);
    }

    @Step("Click to Quanlity Radio")
    public void clickToQualityRadio(String rattingValue) {
        waitForElementVisible(driver, EditReviewPageUI.DYNAMIC_QUANLITY_RADIO_BY_VALUE, rattingValue);
        clickToElement(driver, EditReviewPageUI.DYNAMIC_QUANLITY_RADIO_BY_VALUE, rattingValue);
    }

    @Step("Enter To Summary of Review textbox")
    public void enterToSummarReviewTextbox(String string) {
        waitForElementVisible(driver, EditReviewPageUI.SUMMARY_REVIEW_TEXTBOX);
        sendKeysToElement(driver, EditReviewPageUI.SUMMARY_REVIEW_TEXTBOX, string);
    }

    @Step("Enter To Review textarea")
    public void enterToReviewTextarea(String string) {
        waitForElementVisible(driver, EditReviewPageUI.REVIEW_TEXTAREA);
        sendKeysToElement(driver, EditReviewPageUI.REVIEW_TEXTAREA, string);
    }

    @Step("Select status in Status dropdown")
    public void selectInStatusDropdown(String action) {
        waitForElementVisible(driver, EditReviewPageUI.STATUS_DROPDOWN);
        selectItemDropdown(driver, EditReviewPageUI.STATUS_DROPDOWN, action);
    }

    @Step("Click to Save Review button")
    public void clickToSaveReviewButton() {
        waitForElementVisible(driver, EditReviewPageUI.SAVE_REVIEW_BUTTON);
        clickToElement(driver, EditReviewPageUI.SAVE_REVIEW_BUTTON);
    }
}
