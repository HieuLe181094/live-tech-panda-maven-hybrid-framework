package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.EditReviewPageUI;
import interfaces.admin.OrderPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrdersP0 extends BasePage {
    public OrdersP0(WebDriver driver){
        super(driver);
    }

    @Step("Select status in Action dropdown")
    public void selectStatusInActionDropdown(String action) {
        waitForElementVisible(driver, OrderPageUI.ACTION_DROPDOWN);
        selectItemDropdown(driver, OrderPageUI.ACTION_DROPDOWN, action);
    }

    @Step("Select the checkbox next to first order")
    public void selectAnyCheckbox() {
        waitForElementClickable(driver, OrderPageUI.ROW_CHECKBOXES);
        checkToCheckboxRadio(driver, OrderPageUI.ROW_CHECKBOXES);
    }

    @Step("Click to Submit button")
    public void clickToSubmitButton() {
        waitAndClickToElement(driver, OrderPageUI.SUBMIT_BUTTON);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Click to Search button")
    public void clickToSearchButton() {
        waitAndClickToElement(driver, OrderPageUI.SEARCH_BUTTON);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Get a Invoice error message")
    public String getInvoiceErrorMessage() {
        waitForElementVisible(driver, OrderPageUI.INVOICE_ERROR_MESSAGE);
        return getElementText(driver, OrderPageUI.INVOICE_ERROR_MESSAGE);
    }

    @Step("Select status filter")
    public void selectStatusFilterDropdown(String status) {
        waitForElementVisible(driver, OrderPageUI.STATUS_DROPDOWN);
        selectItemDropdown(driver, OrderPageUI.STATUS_DROPDOWN, status);
    }

    @Step("Select status in Actions dropdown")
    public void selectInActionDropdown(String action) {
        waitForElementVisible(driver, OrderPageUI.ACTION_DROPDOWN);
        selectItemDropdown(driver, OrderPageUI.ACTION_DROPDOWN, action);
    }

    @Step("Select view per page: {value}")
    public void selectViewPerPage(String value) {
        waitForElementClickable(driver, OrderPageUI.VIEW_PER_PAGE_DROPDOWN);
        selectItemDropdown(driver, OrderPageUI.VIEW_PER_PAGE_DROPDOWN, value);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Wait until table has {value} row")
    public void waitForRowCount(int expected) {
        waitForNumberOfElements(driver, OrderPageUI.ORDER_ROW, expected);
    }

    @Step("Get value of selected view page")
    public String getSelectedViewPage() {
        return getSelectItemInDropdown(driver, OrderPageUI.VIEW_PER_PAGE_DROPDOWN);

    }

    @Step("Get value of row count")
    public int getRowCount() {
        return getListElementSize(driver, OrderPageUI.ORDER_ROW);
    }

    @Step("Click to Select Visible link")
    public void clickToSeclectVisibleLink() {
        waitAndClickToElement(driver, OrderPageUI.SELECT_VISIBLE_LINK);
    }

    @Step("Click to Unselect Visible link")
    public void clickToUnselectVisibleLink() {
        waitAndClickToElement(driver, OrderPageUI.UNSELECT_VISIBLE_LINK);
    }

    @Step("Get items selected count")
    public int getItemsSelectedCount() {
       return Integer.parseInt(getElementText(driver, OrderPageUI.ITEM_SELECTED_COUNT).trim());
    }

    @Step("Get checked checkboxes count")
    public int getCheckedCheckboxCount() {
        return (int) getListElement(driver, OrderPageUI.ROW_CHECKBOXES).stream()
                .filter(WebElement::isSelected).count();
    }
}
