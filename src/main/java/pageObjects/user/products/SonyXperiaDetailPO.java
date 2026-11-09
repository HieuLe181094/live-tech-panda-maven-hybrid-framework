package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.SonyXperiaDetailPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class SonyXperiaDetailPO extends BasePage {
    public SonyXperiaDetailPO(WebDriver driver) {
        super(driver);
    }


    @Step(" Get the cost of Sony Xperia price in from detail page")
    public String getSonyXperiaPriceInDetailPage() {
        waitForElementVisible(driver, SonyXperiaDetailPageUI.SONY_XPERIA_PRICE_IN_DETAIL_PAGE);
        return getElementText(driver, SonyXperiaDetailPageUI.SONY_XPERIA_PRICE_IN_DETAIL_PAGE);
    }
}
