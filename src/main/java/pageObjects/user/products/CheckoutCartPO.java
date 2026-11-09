package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.CheckoutCartPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class CheckoutCartPO extends BasePage {
    public CheckoutCartPO(WebDriver driver) {
        super(driver);
    }


    @Step("Enter to Discount code with {value}")
    public void enterToDiscountCodesTextbox(String code) {
        waitForElementVisible(driver, CheckoutCartPageUI.DISCOUNT_CODES_TEXTBOX);
        sendKeysToElement(driver, CheckoutCartPageUI.DISCOUNT_CODES_TEXTBOX,code);
    }

    @Step("Click to Apply button")
    public void enterToApplyButton() {
        waitAndClickToElement(driver, CheckoutCartPageUI.APPLY_BUTTON);
        acceptAlert(driver);
    }

    @Step("Get Discount Price")
    public String getDiscountPrice() {
        waitForElementVisible(driver, CheckoutCartPageUI.DISCOUNT_PRICE);
        return getElementText(driver, CheckoutCartPageUI.DISCOUNT_PRICE);
    }

    @Step("Get Grand Total Price")
    public String getGrandTotalPrice() {
        waitForElementVisible(driver, CheckoutCartPageUI.DISCOUNT_CODES_TEXTBOX);
        return getElementText(driver, CheckoutCartPageUI.DISCOUNT_CODES_TEXTBOX);
    }

    @Step("Change value in to QTY textbox of Sony Xperia")
    public void enterToQTYTextbox(String value) {
        waitForElementVisible(driver, CheckoutCartPageUI.QTY_TEXTBOX);
        sendKeysToElement(driver, CheckoutCartPageUI.QTY_TEXTBOX, value);
    }

    @Step("Click to UPDATE SHOPPING CART button ")
    public void clickToUpdateShoppingCartButton() {
        waitForElementVisible(driver, CheckoutCartPageUI.UPDATE_SHOPPING_CART_BUTTON);
        clickToElementByJS(driver, CheckoutCartPageUI.UPDATE_SHOPPING_CART_BUTTON);
        acceptAlert(driver);
    }

    @Step("Get Over product error message")
    public String getOverProductErrorMessage() {
        waitForElementVisible(driver, CheckoutCartPageUI.OVER_PRODUCT_ERROR_MESSAGE);
        return getElementText(driver, CheckoutCartPageUI.OVER_PRODUCT_ERROR_MESSAGE);
    }

    @Step("Get Maximum quanlity error message")
    public String getMaximumErrorMessage() {
        waitForElementVisible(driver, CheckoutCartPageUI.MAXIMUM_ERROR_MESSAGE);
        return getElementText(driver, CheckoutCartPageUI.MAXIMUM_ERROR_MESSAGE);
    }

    @Step("Click to Empty Cart Link")
    public void clickOnEmptyCartLink() {
        waitAndClickToElement(driver, CheckoutCartPageUI.EMPTY_CART_LINK);
        acceptAlert(driver);
    }

    @Step("Get Shopping cart is empty title")
    public String getEmptyCartTitle() {
        waitForElementVisible(driver, CheckoutCartPageUI.EMPTY_CART_TITLE);
        return getElementText(driver, CheckoutCartPageUI.EMPTY_CART_TITLE);
    }

    @Step("Get Shopping cart is empty message")
    public String getEmptyCartMessage() {
        waitForElementVisible(driver, CheckoutCartPageUI.EMPTY_CART_MESSAGE);
        return getElementText(driver, CheckoutCartPageUI.EMPTY_CART_MESSAGE);
    }
}
