package admin;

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
import pageObjects.admin.AdminDashboardPO;
import pageObjects.admin.AdminHomePO;
import pageObjects.admin.AllReviewsP0;
import pageObjects.admin.EditReviewP0;
import pageObjects.user.MyAccountPO;
import pageObjects.user.RegisterPO;
import pageObjects.user.UserHomePO;
import pageObjects.user.UserLoginPO;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.ReviewPO;
import pageObjects.user.products.SamSungDetailsPO;
import pageObjects.user.products.TVMenuPO;
import pageObjects.user.sidebar.AccountDashboardPO;
import pageObjects.user.sidebar.AccountInformationPO;
import utilities.ConfigReader;
import utilities.FakerNet;

@Epic("Backend - BE")
@Feature("Create new account (FE) - Login to Backend (Check account created success)")
public class AccountAndReviewTest extends BaseTest {
    String userUrl = ConfigReader.getUserUrl();
    String adminUrl = ConfigReader.getAdminUrl();

    UserHomePO userHomePage;
    UserLoginPO userLoginPage;
    RegisterPO registerPage;
    MyAccountPO myAccountPage;
    AccountDashboardPO accountDashboardPage;
    AccountInformationPO accountInforPage;
    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;
    MobileMenuPO mobileMenuPage;
    TVMenuPO tiviMenuPage;
    SamSungDetailsPO samSungDetailsPage;
    ReviewPO reviewPage;
    AllReviewsP0 allReviewsPage;
    EditReviewP0 editReviewPage;

    private FakerNet faker;
    String firstName, lastName, emailAddress, password, newFirstName, newLastName,
    newEmailAddress, newPassword, nickname;

    @BeforeClass
    public void beforeClass() {
        getBrowserDriver(ConfigReader.getUserUrl(), resolveBrowser());
        faker = FakerNet.getFaker();
        firstName = faker.getFirstName();
        lastName = faker.getLastName();
        emailAddress = faker.getEmailAddress();
        password = faker.getPassword();
        newFirstName = faker.getFirstName();
        newLastName = faker.getLastName();
        newEmailAddress = faker.getEmailAddress();
        newPassword = faker.getPassword();
        nickname = faker.getNickname();
    }

    @Story("Create new account (Front End) - Login in Backend (Check account created success)")
    @Test
    public void TC_01_01_Create_new_Account_in_FE(){
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        userHomePage.clickToAccountAtHeader();
        userHomePage.clickToLinkAtHeader("Register");
        registerPage = PageGenerator.getPageInstance(RegisterPO.class, getDriver());
        registerPage.enterToFirstnameTextbox(firstName);
        registerPage.enterToLastnameTextbox(lastName);
        registerPage.enterToEmailTextbox(emailAddress);
        registerPage.enterToPasswordTextbox(password);
        registerPage.enterToConfirmPasswordTextbox(password);
        registerPage.clickToRegisterButton();
        myAccountPage = PageGenerator.getPageInstance(MyAccountPO.class, getDriver());
        Assert.assertEquals(myAccountPage.getRegisterSuccessfullyMessage(),"Thank you for registering with Main Website Store.");
    }

    @Story("Update account in Front End")
    @Test(dependsOnMethods = "TC_01_01_Create_new_Account_in_FE")
    public void TC_01_02_Update_account_info_in_FE(){
        myAccountPage.openSideBar("Account Information");
        accountInforPage = PageGenerator.getPageInstance(AccountInformationPO.class, getDriver());
        Assert.assertEquals(accountInforPage.getFirstnameValue(),firstName);
        Assert.assertEquals(accountInforPage.getLastNameValue(),lastName);
        Assert.assertEquals(accountInforPage.getEmailAddressValue(), emailAddress);

        accountInforPage.enterToFirstNameTextbox(newFirstName);
        accountInforPage.enterToLastNameTextbox(newLastName);
        accountInforPage.enterToEmailAddressTextbox(newEmailAddress);
        accountInforPage.enterToCurrentPassword(password);
        accountInforPage.clickToSaveButton();
        accountDashboardPage = PageGenerator.getPageInstance(AccountDashboardPO.class, getDriver());
        Assert.assertEquals(accountDashboardPage.getUpdateInforSuccessMessage(),
                "The account information has been saved.");
    }

    @Story(" Check account created and Delete account in Backend")
    @Test(dependsOnMethods = "TC_01_02_Update_account_info_in_FE")
    public void TC_01_03_Check_account_created_and_Delete_account_in_BE(){
        closeBrowser();
        getBrowserDriver(ConfigReader.getAdminUrl(), resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminHomePage.enterToUserNameTextbox(GlobalContains.PANDA_ADMIN_USERNAME);
        adminHomePage.enterToPasswordTextbox(GlobalContains.PANDA_ADMIN_PASSWORD);
        adminDashboardPage = adminHomePage.enterToLoginButton();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();

        // Check account created in FE
        adminDashboardPage.searchAccountByEmail(newEmailAddress);
        Assert.assertTrue(adminDashboardPage.isAccountCreatedInFEDisplayed(newFirstName + " " + newLastName, newEmailAddress));

        // Delete account
        adminDashboardPage.selectCheckboxByEmail();
        adminDashboardPage.selectInActionsDropdown("Delete");
        adminDashboardPage.clickToSubmitButton();
        Assert.assertEquals(adminDashboardPage.getDeleteAccountSuccessMessage(),"Total of 1 record(s) were deleted.");

        // Verify account is undisplayed
        adminDashboardPage.searchAccountByEmail(newEmailAddress);
        Assert.assertEquals(adminDashboardPage.getNoRecordMessage(),"No records found.");
    }

    @Story("Add review product in FE")
    @Test
    public void TC_01_04_Add_review_in_FE(){
        closeBrowser();
        getBrowserDriver(ConfigReader.getUserUrl(), resolveBrowser());
        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        userHomePage.clickToTiviMenu();
        tiviMenuPage = PageGenerator.getPageInstance(TVMenuPO.class, getDriver());
        tiviMenuPage.clickToSamSungProductLink();
        samSungDetailsPage = PageGenerator.getPageInstance(SamSungDetailsPO.class, getDriver());
        samSungDetailsPage.clickToAddReviewLinkByProductName("Samsung LCD");
        reviewPage = PageGenerator.getPageInstance(ReviewPO.class, getDriver());
        reviewPage.clickToQualityRadio("5");
        reviewPage.enterToThoughtTextare("good");
        reviewPage.enterToYourReviewTextbox("good");
        reviewPage.enterToYourNicknameTextbox(nickname);
        reviewPage.clickToSubmitReviewButton();

        userHomePage = PageGenerator.getPageInstance(UserHomePO.class, getDriver());
        Assert.assertEquals(userHomePage.getReviewSuccessMessage(),"Your review has been accepted for moderation.");
    }

    @Story("Edit review in BE")
    @Test(dependsOnMethods = "TC_01_04_Add_review_in_FE")
    public void TC_01_05_Edit_review_in_BE(){
        closeBrowser();
        getBrowserDriver(ConfigReader.getAdminUrl(), resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminHomePage.enterToUserNameTextbox(GlobalContains.PANDA_ADMIN_USERNAME);
        adminHomePage.enterToPasswordTextbox(GlobalContains.PANDA_ADMIN_PASSWORD);
        adminDashboardPage = adminHomePage.enterToLoginButton();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();

        adminDashboardPage.openAllReviewsPage();
        allReviewsPage = PageGenerator.getPageInstance(AllReviewsP0.class, getDriver());
        allReviewsPage.searchReviewByNickname(nickname);
        allReviewsPage.clickToEditButton();

        editReviewPage = PageGenerator.getPageInstance(EditReviewP0.class, getDriver());
        editReviewPage.clickToQualityRadio("4");
        editReviewPage.enterToSummarReviewTextbox("excellent");
        editReviewPage.enterToReviewTextarea("excellent");
        editReviewPage.selectInStatusDropdown("Approved");
        editReviewPage.clickToSaveReviewButton();

        allReviewsPage = PageGenerator.getPageInstance(AllReviewsP0.class, getDriver());
        Assert.assertEquals(allReviewsPage.getEditReviewSuccessMesssage(),"The review has been saved.");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
