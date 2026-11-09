package pageObjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageObjects.admin.*;
import pageObjects.user.RegisterPO;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import pageObjects.user.products.*;
import pageObjects.user.sidebar.AccountInformationPO;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class PageGenerator {
    public static <T extends BasePage> T getPageInstance(Class<T> pageClass, WebDriver driver){
        try {
            Constructor<T> constructor = pageClass.getConstructor(WebDriver.class);
            return constructor.newInstance(driver);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(pageClass.getSimpleName()
                    + " must have a public constructor(WebDriver)", e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException("Constructor of " + pageClass.getSimpleName()
                    + " threw an exception", e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Can not init page class: " + pageClass.getSimpleName(), e);
        }
    }

    // USER SITE
    public static UserHomePO getUserHomePage(WebDriver driver){
        return new UserHomePO(driver);
    }

    public static RegisterPO getRegisterPage(WebDriver driver){
        return new RegisterPO(driver);
    }

    public static UserLoginPO getUserLoginPage(WebDriver driver){
        return new UserLoginPO(driver);
    }

    public static AccountInformationPO getAccountInfoPage(WebDriver driver){return new AccountInformationPO(driver);}

    public static MobileMenuPO getMobileMenuPage(WebDriver driver) {return new MobileMenuPO(driver);}

    public static TVMenuPO getTiviMenuPage(WebDriver driver) {return new TVMenuPO(driver);}

    public static SonyXperiaDetailPO getSonyXperiaDetailPage(WebDriver driver) {return new SonyXperiaDetailPO(driver);}

    public static CheckoutCartPO getCheckoutCartPage(WebDriver driver) {return new CheckoutCartPO(driver);}

    public static ComparePO getComparePage(WebDriver driver) {return new ComparePO(driver);}

    public static WishlistPO getWishlistPage(WebDriver driver) {return new WishlistPO(driver);}

    public static ShareWishlistPO getShareWishlistPage(WebDriver driver) {return new ShareWishlistPO(driver);}

    public static SamSungDetailsPO getSamSungDetailPage(WebDriver driver) {return new SamSungDetailsPO(driver); }

    public static ReviewPO getReviewPage(WebDriver driver) {return new ReviewPO(driver); }

    public static AdvanceSearchPO getAdvanceSearchPage(WebDriver driver) {return new AdvanceSearchPO(driver); }

    public static ResultAdvanceSearchP0 getResultAdvanceSearchPage(WebDriver driver) {return new ResultAdvanceSearchP0(driver); }

    // ADMIN SITE
    public static AdminHomePO getAdminHomePage(WebDriver driver) {return new AdminHomePO(driver); }

    public static AdminDashboardPO getAdminDashboardPage(WebDriver driver) { return  new AdminDashboardPO(driver); }

    public static AllReviewsP0 getAllReviewsPage(WebDriver driver) {return new AllReviewsP0(driver); }

    public static EditReviewP0 getEditReviewPage(WebDriver driver) {return new EditReviewP0(driver); }

    public static OrdersP0 getOrdersPage(WebDriver driver) {return new OrdersP0(driver); }

    public static PendingReviewP0 getPendingReviewPage(WebDriver driver) {return new PendingReviewP0(driver); }
}
