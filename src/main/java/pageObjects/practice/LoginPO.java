package pageObjects.practice;

import commons.BasePage;
import interfaces.practic.LoginPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class LoginPO extends BasePage {
    public LoginPO(WebDriver driver) {
        super(driver);
    }

    @Step("Enter to Username Textbox: {username}")
    public void enterToUsernameTextbox(String username) {
        waitForElementVisible(driver, LoginPageUI.USERNAME_TEXTBOX);
        sendKeysToElement(driver, LoginPageUI.USERNAME_TEXTBOX, username);
    }

    @Step("Enter to Password Textbox")
    public void enterToPasswordTextbox(String password) {
        waitForElementVisible(driver, LoginPageUI.PASSWORD_TEXTBOX);
        sendKeysToElement(driver, LoginPageUI.PASSWORD_TEXTBOX, password);
    }

    @Step("Click to Login Button")
    public void clickToLoginButton() {
        waitForElementClickable(driver, LoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, LoginPageUI.LOGIN_BUTTON);
    }
}
