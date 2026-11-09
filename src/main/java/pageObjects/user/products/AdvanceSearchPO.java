package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.AdvanceSearchPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;

public class AdvanceSearchPO extends BasePage {
    public AdvanceSearchPO(WebDriver driver) {
        super(driver);
    }

    @Step("Enter value: {} to Min Price Textbox")
    public void enterToMinPriceTextbox(String minValue) {
        waitForElementVisible(driver, AdvanceSearchPageUI.MIN_PRICE_TEXTBOX);
        sendKeysToElement(driver, AdvanceSearchPageUI.MIN_PRICE_TEXTBOX, minValue);
    }

    @Step("Enter value: {} to Max Price Textbox")
    public void enterToMaxPriceTextbox(String maxValue) {
        waitForElementVisible(driver, AdvanceSearchPageUI.MAX_PRICE_TEXTBOX);
        sendKeysToElement(driver, AdvanceSearchPageUI.MAX_PRICE_TEXTBOX, maxValue);
    }

    @Step("Click to Search Button")
    public ResultAdvanceSearchP0 clickToSearchButton() {
        waitAndClickToElement(driver, AdvanceSearchPageUI.SEARCH_BUTTON);
        return PageGenerator.getPageInstance(ResultAdvanceSearchP0.class, driver);
    }
}
