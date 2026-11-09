package pageObjects.user.products;

import commons.BasePage;
import interfaces.user.products.ResultAdvanceSearchPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ResultAdvanceSearchP0 extends BasePage {
    public ResultAdvanceSearchP0(WebDriver driver) {
        super(driver);
    }

    @Step("Verify result message shows {expectedCount} item(s)")
    public boolean isResultMessageDisplayed(int expectedCount) {
        waitForElementVisible(driver, ResultAdvanceSearchPageUI.RESULT_MESSAGE);
        return getElementText(driver, ResultAdvanceSearchPageUI.RESULT_MESSAGE).
                trim().equals(expectedCount + " item(s)");
    }

    @Step("Get product names in the result list")
    public List<String> getProductNames() {
        waitForListElementVisible(driver, ResultAdvanceSearchPageUI.PRODUCT_NAMES);
        List<String> names = new ArrayList<>();
        for (WebElement e : getListElement(driver, ResultAdvanceSearchPageUI.PRODUCT_NAMES)) {
            names.add(e.getText().trim());
        }
        return names;
    }

    @Step("Verify all product prices are between {min} and {max}")
    public boolean areAllPriceInRange(double min, double max) {
        waitForListElementVisible(driver, ResultAdvanceSearchPageUI.PRODUCT_PRICES);
        for (WebElement e: getListElement(driver, ResultAdvanceSearchPageUI.PRODUCT_PRICES)){
            double price = Double.parseDouble((e.getText().replace("$","").replace(",", "").trim()));
            if (price < min || price > max) {
                return  false;
            }
        }
        return true;
    }
}
