package admin;

import commons.BaseTest;
import commons.GlobalContains;
import interfaces.admin.PendingReviewPageUI;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.admin.AdminDashboardPO;
import pageObjects.admin.AdminHomePO;
import pageObjects.admin.EditReviewP0;
import pageObjects.admin.PendingReviewP0;
import pageObjects.user.UserHomePO;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.ReviewPO;
import pageObjects.user.products.SonyXperiaDetailPO;
import utilities.ConfigReader;
import utilities.FakerNet;

@Epic("Backend")
@Feature("Verify the product review mechanism")
public class ReviewMechanismTest extends BaseTest {
    String userUrl = ConfigReader.getUserUrl();
    String adminUrl = ConfigReader.getAdminUrl();

    UserHomePO userHomePage;
    ReviewPO reviewPage;
    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;
    PendingReviewP0 pendingReviewPage;
    EditReviewP0 editReviewPage;
    MobileMenuPO mobileMenuPage;
    SonyXperiaDetailPO sonyXperiaDetailPage;

    String nickname;
    private FakerNet fakerNet;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(userUrl, resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        fakerNet = FakerNet.getFaker();
        nickname = fakerNet.getNickname() + generateFakenumber();
    }

    @Story("Submit review as guest in FE")
    @Test
    public void TC_03_01_Submit_review_as_guest_in_FE(){
        closeBrowser();
        getBrowserDriver(userUrl + "index.php/review/product/list/id/1/", resolveBrowser());
        reviewPage = PageGenerator.getPageInstance(ReviewPO.class, getDriver());
        reviewPage.clickToQualityRadio("5");
        reviewPage.enterToThoughtTextare("good");
        reviewPage.enterToYourReviewTextbox("good");
        reviewPage.enterToYourNicknameTextbox(nickname);
        reviewPage.clickToSubmitReviewButton();
    }

    @Story("Approve review in BE")
    @Test(dependsOnMethods = "TC_03_01_Submit_review_as_guest_in_FE")
    public void TC_03_02_Approve_review_in_BE(){
        // login to Admin
        closeBrowser();
        getBrowserDriver(adminUrl, resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminDashboardPage = adminHomePage.loginToAdmin();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();

        adminDashboardPage.openPendingReviewPage();
        pendingReviewPage = PageGenerator.getPageInstance(PendingReviewP0.class, getDriver());
        pendingReviewPage.searchReviewByNickname(nickname);
        pendingReviewPage.clickToEditReviewByNickname(nickname);
        editReviewPage = PageGenerator.getPageInstance(EditReviewP0.class,getDriver());
        editReviewPage.selectInStatusDropdown("Approved");
        editReviewPage.clickToSaveReviewButton();
        pendingReviewPage = PageGenerator.getPageInstance(PendingReviewP0.class, getDriver());
        Assert.assertEquals(pendingReviewPage.getEditReviewSuccessMesssage(),"The review has been saved.");
    }

    @Story("Verify approved review shown in FE")
    @Test(dependsOnMethods = "TC_03_02_Approve_review_in_BE")
    public void TC_03_03_Verify_approved_review_shown_in_FE(){
        closeBrowser();
        getBrowserDriver(userUrl, resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        userHomePage.clickToMobileMenu();
        mobileMenuPage = PageGenerator.getPageInstance(MobileMenuPO.class, getDriver());
        mobileMenuPage.clickToSonyXperiaDetailLink();
        sonyXperiaDetailPage = PageGenerator.getPageInstance(SonyXperiaDetailPO.class, getDriver());
        sonyXperiaDetailPage.clickToAddReviewLinkByProductName("Sony Xperia");
        reviewPage = PageGenerator.getPageInstance(ReviewPO.class, getDriver());
        Assert.assertTrue(reviewPage.isReviewDisplayedByNickname(nickname));
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}


