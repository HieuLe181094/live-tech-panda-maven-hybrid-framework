package pageObjects.admin;

import commons.BasePage;
import commons.GlobalContains;
import interfaces.admin.AdminHomePageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;

public class AdminHomePO extends BasePage {
    public AdminHomePO(WebDriver driver){
        super(driver);
    }

    @Step("Enter value: {} to UserName Textbox")
    public void enterToUserNameTextbox(String username) {
        waitForElementVisible(driver, AdminHomePageUI.USERNAME_TEXTBOX);
        sendKeysToElement(driver, AdminHomePageUI.USERNAME_TEXTBOX, username);
    }

    @Step("Enter value: {} to Password Textbox")
    public void enterToPasswordTextbox(String password) {
        waitForElementVisible(driver, AdminHomePageUI.PASSWORD_TEXTBOX);
        sendKeysToElement(driver, AdminHomePageUI.PASSWORD_TEXTBOX, password);
    }

    @Step("Click to Login button")
    public AdminDashboardPO enterToLoginButton() {
        waitAndClickToElement(driver, AdminHomePageUI.LOGIN_BUTTON);
        return PageGenerator.getPageInstance(AdminDashboardPO.class, driver);
    }

    @Step("Login to admin with username and password")
    public AdminDashboardPO loginToAdmin() {
        enterToUserNameTextbox(GlobalContains.PANDA_ADMIN_USERNAME);
        enterToPasswordTextbox(GlobalContains.PANDA_ADMIN_PASSWORD);
        return enterToLoginButton();
    }
}
