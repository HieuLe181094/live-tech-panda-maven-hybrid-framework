package pageObjects.user;

import commons.BasePage;
import interfaces.user.products.MyAccountPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class MyAccountPO extends BasePage {
    public MyAccountPO(WebDriver driver) {
        super(driver);
    }

    @Step("Get Register Successfully Message")
    public String getRegisterSuccessfullyMessage() {
        waitForElementVisible(driver, MyAccountPageUI.REGISTER_SUCCESS_MESSAGE);
        return getElementText(driver, MyAccountPageUI.REGISTER_SUCCESS_MESSAGE);
    }

}
