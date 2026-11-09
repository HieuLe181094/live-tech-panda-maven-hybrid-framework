package pageObjects.admin;

import commons.BasePage;
import interfaces.admin.AdminDashboardPageUI;
import interfaces.admin.AdminHomePageUI;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

import java.util.Collection;
import java.util.List;

public class AdminDashboardPO extends BasePage {
    public AdminDashboardPO(WebDriver driver){
        super(driver);
    }

    @Step("Close Incoming Message Popup")
    public void closeIncomingMessagePopupIfPresent() {
        try {
            waitForElementVisible(driver, AdminDashboardPageUI.MESSSAGE_POPUP_CLOSE_LINK);
            clickToElement(driver, AdminDashboardPageUI.MESSSAGE_POPUP_CLOSE_LINK);
            waitForElementInvisible(driver, AdminDashboardPageUI.MESSSAGE_POPUP_CLOSE_LINK);
        } catch (StaleElementReferenceException e){

        }
    }

    @Step("Search account created in FE by Email")
    public void searchAccountByEmail(String email) {
        waitForElementVisible(driver, AdminDashboardPageUI.EMAIL_SEARCH_TEXTBOX);
        sendKeysToElement(driver, AdminDashboardPageUI.EMAIL_SEARCH_TEXTBOX, email);
        clickToElement(driver, AdminDashboardPageUI.SEARCH_BUTTON);
        waitForElementInvisible(driver, AdminDashboardPageUI.LOADING_MASK);
    }

    @Step("Verify account created in FE is displayed")
    public boolean isAccountCreatedInFEDisplayed(String fullName, String email) {
        waitForElementVisible(driver, AdminDashboardPageUI.CUSTOMER_ROW_BY_NAME_AND_EMAIL, fullName, email);
        return isElementDisplayed(driver, AdminDashboardPageUI.CUSTOMER_ROW_BY_NAME_AND_EMAIL, fullName, email);
    }

    @Step("Select customer checkbox by email")
    public void selectCheckboxByEmail() {
        waitForElementClickable(driver, AdminDashboardPageUI.SELECT_OPTION_CHECKBOX);
        checkToCheckboxRadio(driver, AdminDashboardPageUI.SELECT_OPTION_CHECKBOX);
    }

    @Step("Select action in Actions dropdown")
    public void selectInActionsDropdown(String action) {
        waitForElementVisible(driver, AdminDashboardPageUI.ACTION_DROPDOWN);
        selectItemDropdown(driver, AdminDashboardPageUI.ACTION_DROPDOWN, action);
    }

    @Step("Click to Submit button")
    public void clickToSubmitButton() {
        waitAndClickToElement(driver, AdminDashboardPageUI.SUBMIT_BUTTON);
        acceptAlertIfPresent(driver);
    }

    @Step("Get a delete account success message")
    public String getDeleteAccountSuccessMessage() {
        waitForElementVisible(driver, AdminDashboardPageUI.DELETE_ACCOUNT_SUCCESS_MESSAGE);
        return getElementText(driver, AdminDashboardPageUI.DELETE_ACCOUNT_SUCCESS_MESSAGE);
    }

    @Step("Get No record message")
    public String getNoRecordMessage() {
        waitForElementVisible(driver, AdminDashboardPageUI.NO_RECORD_MESSAGE);
        return getElementText(driver, AdminDashboardPageUI.NO_RECORD_MESSAGE);
    }

    @Step("Open All reviews page")
    public void openAllReviewsPage() {
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Catalog");
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Reviews and Ratings");
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Customer Reviews");
        waitForElementClickable(driver, AdminDashboardPageUI.MENU_ITEM, "All Reviews");
        clickToElement(driver, AdminDashboardPageUI.MENU_ITEM, "All Reviews");
    }

    @Step("Open Orders page")
    public void openOrdersPage() {
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Sales");
        waitForElementClickable(driver, AdminDashboardPageUI.MENU_ITEM, "Orders");
        clickToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Orders");
    }

    @Step("Open Pending review page")
    public void openPendingReviewPage() {
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Catalog");
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Reviews and Ratings");
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Customer Reviews");
        waitForElementClickable(driver, AdminDashboardPageUI.MENU_ITEM, "Pending Reviews");
        clickToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Pending Reviews");

    }

    @Step("Open Invoice page")
    public void openInvoicePage() {
        hoverToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Sales");
        waitForElementClickable(driver, AdminDashboardPageUI.MENU_ITEM, "Invoices");
        clickToElement(driver, AdminDashboardPageUI.MENU_ITEM, "Invoices");
    }

    @Step("Click to Search button")
    public void clickToSearchButton() {
        waitAndClickToElement(driver, AdminDashboardPageUI.SEARCH_BUTTON);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Click to Reset Filter button")
    public void clickToResetFilter() {
        waitAndClickToElement(driver, AdminDashboardPageUI.RESET_FILTER_BUTTON);
        waitForLoadingMaskInvisible(driver);
    }

    @Step("Search by field with value: {}")
    public void searchByField(String value, String... fieldIds) {
        for (String fieldId: fieldIds) {
            waitForElementVisible(driver, AdminDashboardPageUI.FILTER_INPUT_BY_FIELD, fieldId);
            sendKeysToElement(driver, AdminDashboardPageUI.FILTER_INPUT_BY_FIELD, value, fieldId);
        }
        clickToSearchButton();
    }

    @Step("Search Country")
    public void searchByCountry(String country) {
        waitForElementVisible(driver, AdminDashboardPageUI.COUNTRY_DROPDOWN);
        selectItemDropdown(driver, AdminDashboardPageUI.COUNTRY_DROPDOWN, country);
        clickToSearchButton();
    }

    @Step("Get value in the first row")
    public String getFirstRowText() {
        return getElementText(driver, AdminDashboardPageUI.FIRST_ROW);
    }


}
