package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.AdminHomePageUI;
import interfaces.admin.AllReviewsPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;

public class AllReviewsP0 extends BasePage {
    public AllReviewsP0(WebDriver driver){
        super(driver);
    }

    @Step("Search review by Nickname")
    public void searchReviewByNickname(String nickname) {
        waitForElementVisible(driver, AllReviewsPageUI.REVIEW_ROW_BY_NICKNAME);
        sendKeysToElement(driver, AllReviewsPageUI.REVIEW_ROW_BY_NICKNAME, nickname);
        waitAndClickToElement(driver, AllReviewsPageUI.SEARCH_BUTTON);
    }

    @Step("Click to Edit Review Button")
    public void clickToEditButton() {
        waitAndClickToElement(driver, AllReviewsPageUI.EDIT_BUTTON);
    }


}
