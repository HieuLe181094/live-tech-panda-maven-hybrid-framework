package pageObjects.user.products;

import commons.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import interfaces.user.products.ComparePageUI;

import java.util.List;


public class ComparePO extends BasePage {
    public ComparePO(WebDriver driver) {
        super(driver);
    }

    @Step("Get heading of the Compare pop-up")
    public String getHeading() {
        waitForElementVisible(driver, ComparePageUI.HEADIND_COMPARE);
        return getElementText(driver, ComparePageUI.HEADIND_COMPARE);
    }

    @Step("Get name of products that show in the Compare pop-up")
    public List<String> getProductName() {
        waitForListElementVisible(driver, ComparePageUI.PRODUCTS_NAME);
        return getListElementText(driver, ComparePageUI.PRODUCTS_NAME);
    }

    @Step("Click to Close window button of the Compare pop-up")
    public void clickToCloseWindowButton() {
        waitAndClickToElement(driver, ComparePageUI.CLOSE_WINDOW_BUTTON);
    }
}
