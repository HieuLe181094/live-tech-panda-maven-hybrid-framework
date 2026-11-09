package pageObjects.user;

import commons.BasePage;
import interfaces.user.products.UserLoginPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.PageGenerator;
import pageObjects.user.sidebar.AccountDashboardPO;

import java.time.Duration;

public class UserLoginPO extends BasePage {
    public UserLoginPO(WebDriver driver) {
        super(driver);
    }

    @Step("Enter to Email Textbox: {value}")
    public void enterToEmailTextbox(String pandaUserEmail) {
        waitForElementVisible(driver, UserLoginPageUI.EMAIL_TEXTBOX);
        sendKeysToElement(driver, UserLoginPageUI.EMAIL_TEXTBOX, pandaUserEmail);
    }

    @Step("Enter to Password Textbox: {value}")
    public void enterToPasswordTextbox(String pandaUserPassword) {
        waitForElementVisible(driver, UserLoginPageUI.PASSWORD_TEXTBOX);
        sendKeysToElement(driver, UserLoginPageUI.PASSWORD_TEXTBOX, pandaUserPassword);
    }

//    @Step("Click to Login Button")
//    public AccountDashboardPO clickToLoginButton() {
//        waitForElementClickable(driver, UserLoginPageUI.LOGIN_BUTTON);
//        clickToElement(driver, UserLoginPageUI.LOGIN_BUTTON);
//        acceptAlert(driver);
//        return PageGenerator.getPageInstance(AccountDashboardPO.class, driver);
//    }

    @Step("Click to Login Button")
    public AccountDashboardPO clickToLoginButton() {
        waitForElementClickable(driver, UserLoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, UserLoginPageUI.LOGIN_BUTTON);
        acceptAlertIfPresent(driver);
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
                ExpectedConditions.not(ExpectedConditions.urlContains("customer/account/login")));
        return PageGenerator.getPageInstance(AccountDashboardPO.class, driver);
    }
}
