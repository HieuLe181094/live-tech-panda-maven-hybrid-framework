package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.InvoicesPageUI;
import interfaces.admin.PendingReviewPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class InvoicesP0 extends BasePage {
    public InvoicesP0(WebDriver driver){
        super(driver);
    }


    @Step("Click column header: {0}")
    public void clickToColumnHeader(String columnName) {
        waitForElementClickable(driver, InvoicesPageUI.COLUMN_HEADER, columnName);
        clickToElement(driver, InvoicesPageUI.COLUMN_HEADER, columnName);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Get values of column: {0}")
    public List<String> getColumnValues(String columnName) {
        waitForElementVisible(driver, InvoicesPageUI.COLUMN_CELLS, columnName);
        return getListElementText(driver, InvoicesPageUI.COLUMN_CELLS, columnName);
    }
}
