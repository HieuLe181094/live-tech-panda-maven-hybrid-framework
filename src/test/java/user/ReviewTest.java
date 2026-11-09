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
import pageObjects.user.products.ReviewPO;
import pageObjects.user.products.SamSungDetailsPO;
import pageObjects.user.products.TVMenuPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import utilities.ConfigReader;

@Epic ("Front End - User")
@Feature("Review Test")
public class ReviewTest extends BaseTest {
    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    AccountDashboardPO accountDashboardPage;
    TVMenuPO tiviMenuPage;
    SamSungDetailsPO samSungDetailsPage;
    ReviewPO reviewPage;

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

    @Story("Verify the user can Add your Review")
    @Test
    public void TC_09_Verify_the_user_can_Add_your_Review(){
        tiviMenuPage = accountDashboardPage.clickToTiviMenu();
        tiviMenuPage.clickToSamSungProductLink();
        samSungDetailsPage = PageGenerator.getPageInstance(SamSungDetailsPO.class, getDriver());

        samSungDetailsPage.clickToAddReviewLinkByProductName("Samsung LCD");
        reviewPage = PageGenerator.getPageInstance(ReviewPO.class, getDriver());

        reviewPage.enterToThoughtTextare("");
        reviewPage.enterToYourReviewTextbox("");
        reviewPage.enterToYourNicknameTextbox("");
        reviewPage.clickToSubmitReviewButton();
        Assert.assertEquals(reviewPage.getQualityErrorMessage(),"Please select one of each of the ratings above");
        Assert.assertTrue(reviewPage.getThoughtErrorMessage().equalsIgnoreCase("This is a required field."));
        Assert.assertTrue(reviewPage.getYourReviewErrorMessage().equalsIgnoreCase("This is a required field."));
        Assert.assertTrue(reviewPage.getYourNicknameErrorMessage().equalsIgnoreCase("This is a required field."));

        reviewPage.clickToQualityRadio("5");
        reviewPage.enterToThoughtTextare("good");
        reviewPage.enterToYourReviewTextbox("good");
        reviewPage.enterToYourNicknameTextbox("good");
        reviewPage.clickToSubmitReviewButton();
//        System.out.println("AFTER CLICK SUBMIT REVIEW: " + getDriver().getCurrentUrl() + " | " + getDriver().getTitle());

        accountDashboardPage = PageGenerator.getPageInstance(AccountDashboardPO.class, getDriver());
        Assert.assertEquals(accountDashboardPage.getReviewSuccessMessage(),"Your review has been accepted for moderation.");

    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
