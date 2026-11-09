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
import pageObjects.user.products.AdvanceSearchPO;
import pageObjects.user.products.ResultAdvanceSearchP0;
import pageObjects.user.sidebar.AccountDashboardPO;
import utilities.ConfigReader;

import java.util.Arrays;

@Epic("Front End - User")
@Feature("Advance Search")
public class AdvanceSearchTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    AdvanceSearchPO advanceSearchPage;
    ResultAdvanceSearchP0 resultAdvanceSearchPage;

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

    @Story("Verify Search functionality")
    @Test
    public void TC_11_Verify_Search_functionality(){
        advanceSearchPage = accountDashboardPage.clickAdvanceSearchLink();

        advanceSearchPage.enterToMinPriceTextbox("0");
        advanceSearchPage.enterToMaxPriceTextbox("150");
        resultAdvanceSearchPage = advanceSearchPage.clickToSearchButton();
        Assert.assertTrue(resultAdvanceSearchPage.isResultMessageDisplayed(2));
        Assert.assertEquals(resultAdvanceSearchPage.getProductNames(), Arrays.asList("SONY XPERIA", "SAMSUNG GALAXY"));
        Assert.assertTrue(resultAdvanceSearchPage.areAllPriceInRange(0, 150));

        resultAdvanceSearchPage.backToPage(getDriver());
        advanceSearchPage.enterToMinPriceTextbox("151");
        advanceSearchPage.enterToMaxPriceTextbox("1000");
        advanceSearchPage.clickToSearchButton();
        Assert.assertTrue(resultAdvanceSearchPage.isResultMessageDisplayed(3));
        Assert.assertEquals(resultAdvanceSearchPage.getProductNames(), Arrays.asList("IPHONE", "LG LCD", "SAMSUNG LCD"));
        Assert.assertTrue(resultAdvanceSearchPage.areAllPriceInRange(151, 1000));
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
