package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.TiviMenuPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class TVMenuPO extends BasePage {
    public TVMenuPO(WebDriver driver) {
        super(driver);
    }

    @Step("Click on Add To Wishlist of LG LCD product")
    public void clickToAddToWishlistButton0fLG() {
        waitForElementVisible(driver, TiviMenuPageUI.ADD_TO_WISHLIST_BUTTON_LG_LCD);
        clickToElementByJS(driver, TiviMenuPageUI.ADD_TO_WISHLIST_BUTTON_LG_LCD);
    }

    @Step("Click on SamSung Product detail link")
    public void clickToSamSungProductLink() {
        waitAndClickToElement(driver, TiviMenuPageUI.SAMSUNG_PRODUCT_DETAIL_LINK);
    }
}
