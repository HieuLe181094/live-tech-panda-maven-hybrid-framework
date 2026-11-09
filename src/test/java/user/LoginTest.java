package user;

import commons.BaseTest;
import commons.GlobalContains;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.user.sidebar.AccountDashboardPO;
import pageObjects.PageGenerator;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import utilities.ConfigReader;

@Epic("Front End - User")
@Feature("Login")
public class LoginTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(ConfigReader.getUserUrl(), resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
    }

    @Story("Login success to system")
    @Test()
    public void TC_03_Verify_login_success_to_system(){
        userHomePage.clickToAccountAtHeader();
        userHomePage.clickToLinkAtHeader("Log In");
        userLoginPage = PageGenerator.getPageInstance(UserLoginPO.class, getDriver());
        userLoginPage.enterToEmailTextbox(GlobalContains.PANDA_USER_EMAIL);
        userLoginPage.enterToPasswordTextbox(GlobalContains.PANDA_USER_PASSWORD);
        accountDashboardPage = userLoginPage.clickToLoginButton();

        Assert.assertTrue(accountDashboardPage.getDashboardHeaderText().equalsIgnoreCase("My Dashboard"),
                "Header text không khớp");
//        Assert.assertEquals(accountDashboardPage.getDashboardHeaderText().toUpperCase(),"My Dashboard".toUpperCase());
        Assert.assertEquals(accountDashboardPage.getWelcomeMessageText(),"Hello, hiuhiu lele!");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
