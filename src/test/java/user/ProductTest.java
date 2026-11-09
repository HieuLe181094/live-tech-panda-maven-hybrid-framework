package user;

import commons.BaseTest;
import commons.GlobalContains;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.user.products.ComparePO;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.CheckoutCartPO;
import pageObjects.user.products.SonyXperiaDetailPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import pageObjects.PageGenerator;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import utilities.ConfigReader;

import java.util.List;
import java.util.Set;

@Epic("Front End - User")
@Feature("Product test")
public class ProductTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    MobileMenuPO mobileMenuPage;
    SonyXperiaDetailPO sonyXperiaDetailPage;
    ComparePO comparePage;
    CheckoutCartPO checkoutCartPage;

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

    @BeforeMethod
    public void beforeMethod(){
        mobileMenuPage = accountDashboardPage.clickToMobileMenu();
    }

    @Story("Verify that cost of product in list page and details page are equal")
    @Test
    public void TC_04_Verify_product_cost(){
        String sonyXperiaPriceInMobileMenu = mobileMenuPage.getSonyXperiaPriceInMobileMenu();
        System.out.println("Sony Xperia price in Mobile Menu: " + sonyXperiaPriceInMobileMenu);

        sonyXperiaDetailPage = mobileMenuPage.clickToSonyXperiaDetailLink();
        String sonyXperiaPriceInDetailPage = sonyXperiaDetailPage.getSonyXperiaPriceInDetailPage();
        System.out.println("Sony Xperia price in Detail page: " + sonyXperiaPriceInDetailPage);

        System.out.println(sonyXperiaDetailPage.getCurrentUrl(getDriver()));

        Assert.assertEquals(sonyXperiaPriceInMobileMenu, sonyXperiaPriceInDetailPage);
    }

    @Step("Verify that user can't add more 500 items of product")
    @Test
    public void TC_06_(){
        checkoutCartPage = mobileMenuPage.clickToAddToCartOfSonyXperia();

        checkoutCartPage.enterToQTYTextbox("501");
        checkoutCartPage.clickToUpdateShoppingCartButton();
        Assert.assertEquals(checkoutCartPage.getOverProductErrorMessage(),
                "Some of the products cannot be ordered in requested quantity.");
        Assert.assertEquals(checkoutCartPage.getMaximumErrorMessage(),
                "* The maximum quantity allowed for purchase is 500.");

        checkoutCartPage.clickOnEmptyCartLink();
        Assert.assertTrue(checkoutCartPage.getEmptyCartTitle().
                        equalsIgnoreCase("Shopping Cart is Empty"));
        Assert.assertEquals(checkoutCartPage.getEmptyCartMessage(),
                "You have no items in your shopping cart.");

    }

    @Story("Verify that you are able to compare two products")
    @Test
    public void TC_07_Verify_that_you_are_able_to_compare_two_products(){
        mobileMenuPage.clickToAddToCompareOfSonyXperiaLink();
        Assert.assertEquals(mobileMenuPage.getSonyXperiaSuccessMessage(),"The product Sony Xperia has been added to comparison list.");
        mobileMenuPage.clickToAddToCompareOfIphoneLink();
        Assert.assertEquals(mobileMenuPage.getIphoneSuccessMessage(),"The product IPhone has been added to comparison list.");
        mobileMenuPage.clickToCompareButton();

        mobileMenuPage.switchWindowByTitle("Products Comparison List - Magento Commerce");
        comparePage = PageGenerator.getPageInstance(ComparePO.class, getDriver());
        Assert.assertTrue(comparePage.getHeading().equalsIgnoreCase("Compare Products"));

        // check that the products are reflected in it, headlining "compare products" with selected products in it
        List<String> names = comparePage.getProductName();
        Assert.assertEquals(names.size(),2);
        Assert.assertTrue(names.stream().anyMatch(n -> n.equalsIgnoreCase("Sony Xperia")));
        Assert.assertTrue(names.stream().anyMatch(n -> n.equalsIgnoreCase("iPhone")));

        comparePage.clickToCloseWindowButton();
        mobileMenuPage.switchWindowByTitle("Mobile");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        Set<String> handles = getDriver().getWindowHandles();
        if (handles.size() > 1) {
            String mainId = handles.iterator().next(); // cửa sổ mở đầu tiên
            for (String h : handles) {
                if (!h.equals(mainId)) {
                    getDriver().switchTo().window(h);
                    getDriver().close();
                }
            }
            getDriver().switchTo().window(mainId);
        }
    }
    private String mainWindowId;

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
