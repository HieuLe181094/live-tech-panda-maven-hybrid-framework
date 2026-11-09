package pageObjects.user.sidebar;

import commons.BasePage;
import interfaces.user.sidebar.user.AccountInformationPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class AccountInformationPO extends BasePage {
    public AccountInformationPO(WebDriver driver){
    super(driver);}

    @Step("Get First name")
    public String getFirstnameValue() {
        waitForElementVisible(driver, AccountInformationPageUI.FIRSTNAME_TEXTBOX);
        return getElementAttribute(driver, AccountInformationPageUI.FIRSTNAME_TEXTBOX, "value");
    }

    @Step("Get Last name")
    public String getLastNameValue() {
        waitForElementVisible(driver, AccountInformationPageUI.LASTNAME_TEXTBOX);
        return getElementAttribute(driver, AccountInformationPageUI.LASTNAME_TEXTBOX, "value");
    }

    @Step("Get Email Address")
    public String getEmailAddressValue() {
        waitForElementVisible(driver, AccountInformationPageUI.EMAIL_ADDRESS_TEXTBOX);
        return getElementAttribute(driver, AccountInformationPageUI.EMAIL_ADDRESS_TEXTBOX, "value");
    }

    @Step("Enter value: {} to First Name textbox")
    public void enterToFirstNameTextbox(String value) {
        waitForElementVisible(driver, AccountInformationPageUI.FIRSTNAME_TEXTBOX);
        sendKeysToElement(driver, AccountInformationPageUI.FIRSTNAME_TEXTBOX, value);
    }

    @Step("Enter value: {} to Last Name textbox")
    public void enterToLastNameTextbox(String value) {
        waitForElementVisible(driver, AccountInformationPageUI.LASTNAME_TEXTBOX);
        sendKeysToElement(driver, AccountInformationPageUI.LASTNAME_TEXTBOX, value);
    }

    @Step("Enter value: {} to Email Address textbox")
    public void enterToEmailAddressTextbox(String value) {
        waitForElementVisible(driver, AccountInformationPageUI.EMAIL_ADDRESS_TEXTBOX);
        sendKeysToElement(driver, AccountInformationPageUI.EMAIL_ADDRESS_TEXTBOX, value);
    }

    @Step("Enter value: {} to Current Password textbox")
    public void enterToCurrentPassword(String password) {
        waitForElementVisible(driver, AccountInformationPageUI.CURRENT_PASSWORD_TEXTBOX);
        sendKeysToElement(driver, AccountInformationPageUI.CURRENT_PASSWORD_TEXTBOX, password);
    }

    @Step("Click to Save button")
    public void clickToSaveButton() {
        waitAndClickToElement(driver, AccountInformationPageUI.SAVE_BUTTON);
    }
}

