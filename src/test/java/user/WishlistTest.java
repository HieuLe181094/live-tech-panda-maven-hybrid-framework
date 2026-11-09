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
import pageObjects.user.products.ShareWishlistPO;
import pageObjects.user.products.TVMenuPO;
import pageObjects.user.products.WishlistPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import utilities.ConfigReader;

@Epic("Front End - User")
@Feature("Wishlist test")
public class WishlistTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    TVMenuPO tiviMenuPage;
    WishlistPO wishlistPage;
    ShareWishlistPO shareWishlistPage;

    @BeforeClass
    public void beforeClass(){
        // Do ở page wishlist web chuyển từ https sang http nên sử dùng configReader riêng với http
        getBrowserDriver(ConfigReader.getUserHttpUrl(), resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        userHomePage.clickToAccountAtHeader();
        userHomePage.clickToLinkAtHeader("Log In");

        userLoginPage = PageGenerator.getPageInstance(UserLoginPO.class, getDriver());
        userLoginPage.enterToEmailTextbox(GlobalContains.PANDA_USER_EMAIL);
        userLoginPage.enterToPasswordTextbox(GlobalContains.PANDA_USER_PASSWORD);
        accountDashboardPage = userLoginPage.clickToLoginButton();
    }

    @Story("Verify the user can share wishlist to other people using emal")
    @Test
    public void TC_08_Verify_the_user_can_share_wishlist_to_other_people_using_emal(){
        tiviMenuPage = accountDashboardPage.clickToTiviMenu();
        tiviMenuPage.clickToAddToWishlistButton0fLG();
        wishlistPage = PageGenerator.getPageInstance(WishlistPO.class, getDriver());

        Assert.assertEquals(wishlistPage.getWhislistSuccessMessageDisplayed(),
                "LG LCD has been added to your wishlist. Click here to continue shopping.");

        shareWishlistPage = wishlistPage.clickToShareWishlistButton();
        shareWishlistPage.enterToEmailAddressTextarea("lalaland1810@gmail.com");
        shareWishlistPage.enterToMessageTextarea("LG LCD is a good product");
        shareWishlistPage.clickToShareWishlishButton();

        Assert.assertEquals(wishlistPage.getWishlistSharedSuccessfullyMessage(),
                "Your Wishlist has been shared.");
        Assert.assertEquals(wishlistPage.getMyWishlistItem(),"1");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
