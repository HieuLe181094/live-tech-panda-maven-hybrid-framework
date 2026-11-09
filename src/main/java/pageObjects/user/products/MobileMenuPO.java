package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.MobileMenuPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;

public class MobileMenuPO extends BasePage {
    public MobileMenuPO(WebDriver driver) {
        super(driver);
    }

    @Step("Get cost of Sony Xperia mobile in Mobile menu")
    public String getSonyXperiaPriceInMobileMenu() {
        waitForElementVisible(driver, MobileMenuPageUI.SONY_EXPERIA_PRICE_IN_MOBILE_MENU);
        return getElementText(driver, MobileMenuPageUI.SONY_EXPERIA_PRICE_IN_MOBILE_MENU);
    }

    @Step("Click to Sony Xperia detail link")
    public SonyXperiaDetailPO clickToSonyXperiaDetailLink() {
        waitAndClickToElement(driver, MobileMenuPageUI.SONY_XPERIA_DETAIL_LINK);
        return PageGenerator.getPageInstance(SonyXperiaDetailPO.class, driver);
    }

    @Step("Click to Add to cart button of Sony Xperia")
    public CheckoutCartPO clickToAddToCartOfSonyXperia() {
        waitAndClickToElement(driver, MobileMenuPageUI.ADD_TO_CART_BUTTON_SONY_XPERIA);
        return PageGenerator.getPageInstance(CheckoutCartPO.class, driver);
    }

    @Step("Click on Add to Compare button of Sony Xperia product")
    public void clickToAddToCompareOfSonyXperiaLink() {
        waitAndClickToElement(driver, MobileMenuPageUI.ADD_TO_COMPARE_SONY_XPERIA_LINK);
    }

    @Step("Click on Add to Compare button of iPhone product")
    public void clickToAddToCompareOfIphoneLink() {
       waitAndClickToElement(driver, MobileMenuPageUI.ADD_TO_COMPARE_IPHONE_LINK);
    }

    @Step("Click on COMPARE button")
    public void clickToCompareButton() {
        waitAndClickToElement(driver, MobileMenuPageUI.COMPARE_BUTTON);
    }

    @Step("Get a message after adding Sony Xperia product to Compare list successfully")
    public String getSonyXperiaSuccessMessage() {
        waitForElementVisible(driver, MobileMenuPageUI.PRODUCT_SUCCESS_MESSAGE);
        return getElementText(driver, MobileMenuPageUI.PRODUCT_SUCCESS_MESSAGE);
    }

    @Step("Get a message after adding iPhone product to Compare list successfully")
    public String getIphoneSuccessMessage() {
        waitForElementVisible(driver, MobileMenuPageUI.PRODUCT_SUCCESS_MESSAGE);
        return getElementText(driver, MobileMenuPageUI.PRODUCT_SUCCESS_MESSAGE);
    }
}
