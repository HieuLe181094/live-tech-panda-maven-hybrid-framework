package pageObjects.user.sidebar;

import commons.BasePage;
import interfaces.user.sidebar.user.AccountDashboardPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObjects.PageGenerator;
import pageObjects.user.products.AdvanceSearchPO;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.TVMenuPO;

public class AccountDashboardPO extends BasePage {
    public AccountDashboardPO(WebDriver driver){
        super(driver);
    }

    @Step("Get Dashboard Header Text")
    public String getDashboardHeaderText() {
        waitForElementVisible(driver, AccountDashboardPageUI.DASHBOARD_HEADER);
        return getElementText(driver, AccountDashboardPageUI.DASHBOARD_HEADER);
    }

    @Step("Get Welcome Message Text")
    public String getWelcomeMessageText() {
        waitForElementVisible(driver, AccountDashboardPageUI.WELCOME_MESSAGE);
        return getElementText(driver, AccountDashboardPageUI.WELCOME_MESSAGE);
    }

    @Step("Click on Advance Search Link")
    public AdvanceSearchPO clickAdvanceSearchLink() {
        waitAndClickToElement(driver, AccountDashboardPageUI.ADVANCE_SEARCH_LINK);
        return PageGenerator.getPageInstance(AdvanceSearchPO.class, driver);
    }

    @Step("Click on Advance Search Link")
    public String getUpdateInforSuccessMessage() {
        waitForElementVisible(driver, AccountDashboardPageUI.UPDATE_INFOR_SUCCESS_MESSAGE);
        return getElementText(driver, AccountDashboardPageUI.UPDATE_INFOR_SUCCESS_MESSAGE);
    }
}
