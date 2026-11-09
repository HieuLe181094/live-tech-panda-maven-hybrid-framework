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
import pageObjects.PageGenerator;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.CheckoutCartPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import utilities.ConfigReader;

@Epic("Front End - User")
@Feature("Discount coupon")
public class DiscountCouponTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    MobileMenuPO mobileMenuPage;
    CheckoutCartPO shoppingCartPage;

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

    @Story("Verify Discount works correctly")
    @Test
    public void TC_05_Verify_Discount_works_correctly(){
        mobileMenuPage = accountDashboardPage.clickToMobileMenu();

        shoppingCartPage = mobileMenuPage.clickToAddToCartOfSonyXperia();
        shoppingCartPage.enterToDiscountCodesTextbox("GURU50");
        shoppingCartPage.enterToApplyButton();

        Assert.assertEquals(shoppingCartPage.getDiscountPrice(),"-$5.00");

        // Failed at this step
        Assert.assertEquals(shoppingCartPage.getGrandTotalPrice(),"$95.00");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
