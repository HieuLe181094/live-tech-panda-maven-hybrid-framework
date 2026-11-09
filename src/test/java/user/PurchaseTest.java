package user;

import commons.BaseTest;
import commons.GlobalContains;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import pageObjects.user.products.WishlistPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import utilities.ConfigReader;

@Epic("Front End - User")
@Feature("Purchase Product")
public class PurchaseTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    WishlistPO wishlistPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(ConfigReader.getUserUrl(), resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        userHomePage.clickToAccountAtHeader();
        userHomePage.clickToLinkAtHeader("Log In");

        userLoginPage = PageGenerator.getPageInstance(UserLoginPO.class, getDriver());
        userLoginPage.enterToEmailTextbox(GlobalContains.PANDA_USER_EMAIL);
        userLoginPage.enterToPasswordTextbox(GlobalContains.PANDA_USER_PASSWORD);
        accountDashboardPage = userLoginPage.clickToLoginButton();
    }

    @Story("Verify the user is able to purchase product")
    @Test
    public void TC_10_Verify_the_user_is_able_to_purchase_product(){



    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
