package user;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.user.sidebar.AccountInformationPO;
import pageObjects.user.MyAccountPO;
import pageObjects.PageGenerator;
import pageObjects.user.RegisterPO;
import pageObjects.user.UserHomePO;
import utilities.ConfigReader;
import utilities.FakerNet;

@Epic("Font End - User")
@Feature("Register")
public class RegisterTest extends BaseTest {
    UserHomePO userHomePage;
    RegisterPO registerPage;
    MyAccountPO myAccountPage;
    AccountInformationPO accountInforPage;
    private FakerNet faker;
    String firstName, lastName, emailAddress, password;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(ConfigReader.getUserUrl(), resolveBrowser());

        faker = FakerNet.getFaker();
        firstName = faker.getFirstName();
        lastName = faker.getLastName();
        emailAddress = faker.getEmailAddress();
        password = faker.getPassword();
    }

    @Story("Verify Register success to system")
    @Test()
    public void TC_01_Verify_register_success_to_system(){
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

    @Story("Verify user information is correct after registed successfully")
    @Test
    public void TC_02_Verify_user_information_is_correct_after_registed_successfully(){
        myAccountPage.openSideBar("Account Information");
        accountInforPage = PageGenerator.getPageInstance(AccountInformationPO.class, getDriver());

        Assert.assertEquals(accountInforPage.getFirstnameValue(),firstName);
        Assert.assertEquals(accountInforPage.getLastNameValue(),lastName);
        Assert.assertEquals(accountInforPage.getEmailAddressValue(), emailAddress);
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }


}
