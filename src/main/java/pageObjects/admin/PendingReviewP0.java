package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.OrderPageUI;
import interfaces.admin.PendingReviewPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class PendingReviewP0 extends BasePage {
    public PendingReviewP0(WebDriver driver){
        super(driver);
    }

    @Step("Sort reviews by ID")
    public void sortReviewById() {
        waitForElementClickable(driver, PendingReviewPageUI.ID_COLUMN_HEADER);
        clickToElement(driver, PendingReviewPageUI.ID_COLUMN_HEADER);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Open edit page of review by nickname")
    public void clickToEditReviewByNickname(String nickname) {
        waitForElementClickable(driver, PendingReviewPageUI.EDIT_LINK_BY_NICKNAME, nickname);
        clickToElement(driver, PendingReviewPageUI.EDIT_LINK_BY_NICKNAME, nickname);
    }

    @Step("Search review by nickname")
    public void searchReviewByNickname(String nickname) {
        waitForElementVisible(driver, PendingReviewPageUI.NICKNAME_FILTER_TEXTBOX);
        sendKeysToElement(driver, PendingReviewPageUI.NICKNAME_FILTER_TEXTBOX, nickname);
        clickToElement(driver, PendingReviewPageUI.SEARCH_BUTTON);
        waitForLoadingMaskInvisible(driver);
    }
}
