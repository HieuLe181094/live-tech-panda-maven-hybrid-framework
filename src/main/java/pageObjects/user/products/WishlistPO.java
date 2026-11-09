package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.WishlistPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;

public class WishlistPO extends BasePage {
    public WishlistPO(WebDriver driver) {
        super(driver);
    }

    @Step("Get a success message display that LG LCD has been added to your wishlist")
    public String getWhislistSuccessMessageDisplayed() {
        waitForElementVisible(driver, WishlistPageUI.WHISLIST_SUCCESS_MESSAGE);
        return getElementText(driver, WishlistPageUI.WHISLIST_SUCCESS_MESSAGE);
    }

    @Step("Click to Share Wishlist button")
    public ShareWishlistPO clickToShareWishlistButton() {
        waitAndClickToElement(driver, WishlistPageUI.SHARE_WISHLIST_BUTTON);
        return PageGenerator.getPageInstance(ShareWishlistPO.class, driver);
    }

    @Step("Get a message displayed that LG LCD has been shared")
    public String getWishlistSharedSuccessfullyMessage() {
        waitForElementVisible(driver, WishlistPageUI.WHISLIST_SUCCESS_MESSAGE);
        return getElementText(driver, WishlistPageUI.WHISLIST_SUCCESS_MESSAGE);
    }


    @Step("Get item currently in My Wishlist")
    public String getMyWishlistItem() {
        waitForElementVisible(driver, WishlistPageUI.QTY_TEXTBOX_IN_WISHLIST);
        return getElementAttribute(driver, WishlistPageUI.QTY_TEXTBOX_IN_WISHLIST, "value");
    }


}
