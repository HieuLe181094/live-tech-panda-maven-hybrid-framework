package pageObjects.user;

import commons.BasePage;
import interfaces.user.products.RegisterPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class RegisterPO extends BasePage {
    public RegisterPO(WebDriver driver){
        super(driver);
    }

    @Step("Enter First Name Textbox: {value}")
    public void enterToFirstnameTextbox(String value) {
        waitForElementVisible(driver, RegisterPageUI.FIRST_NAME_TEXTBOX);
        sendKeysToElement(driver, RegisterPageUI.FIRST_NAME_TEXTBOX, value);
    }

    @Step("Enter Last Name Textbox: {value}")
    public void enterToLastnameTextbox(String value) {
        waitForElementVisible(driver, RegisterPageUI.LAST_NAME_TEXTBOX);
        sendKeysToElement(driver, RegisterPageUI.LAST_NAME_TEXTBOX,value);
    }

    @Step("Enter Email Textbox: {value}")
    public void enterToEmailTextbox(String value) {
        waitForElementVisible(driver, RegisterPageUI.EMAIL_TEXTBOX);
        sendKeysToElement(driver, RegisterPageUI.EMAIL_TEXTBOX, value);
    }

    @Step("Enter Password Textbox: {value}")
    public void enterToPasswordTextbox(String value) {
        waitForElementVisible(driver, RegisterPageUI.PASSWORD_TEXTBOX);
        sendKeysToElement(driver, RegisterPageUI.PASSWORD_TEXTBOX, value);
    }

    @Step("Enter Confirm Password Textbox: {value}")
    public void enterToConfirmPasswordTextbox(String value) {
        waitForElementVisible(driver, RegisterPageUI.CONFIRM_PASSWORD_TEXTBOX);
        sendKeysToElement(driver, RegisterPageUI.CONFIRM_PASSWORD_TEXTBOX, value);
    }

    @Step("Click to Register button")
    public void clickToRegisterButton() {
        waitAndClickToElement(driver, RegisterPageUI.REGISTER_BUTTON);
        acceptAlertIfPresent(driver);
    }
}
