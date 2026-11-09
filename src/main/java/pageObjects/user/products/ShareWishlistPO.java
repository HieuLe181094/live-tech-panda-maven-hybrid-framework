package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.ShareWishlistPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class ShareWishlistPO extends BasePage {
    public ShareWishlistPO(WebDriver driver) {
        super(driver);
    }


    @Step ("Enter email to the Email Address text area")
    public void enterToEmailAddressTextarea(String mail) {
        waitForElementVisible(driver, ShareWishlistPageUI.EMAIL_ADDRESS_TEXTAREA);
        sendKeysToElement(driver, ShareWishlistPageUI.EMAIL_ADDRESS_TEXTAREA, mail);
    }

    @Step ("Enter email to the Email Address text area")
    public void enterToMessageTextarea(String message) {
        waitForElementVisible(driver, ShareWishlistPageUI.MESSAGE_TEXTAREA);
        sendKeysToElement(driver, ShareWishlistPageUI.MESSAGE_TEXTAREA, message);
    }

    @Step ("Click to SHARE WISHLIST button")
    public void clickToShareWishlishButton() {
        waitAndClickToElement(driver, ShareWishlistPageUI.SHARE_WISHLIST_BUTTON);
    }
}
