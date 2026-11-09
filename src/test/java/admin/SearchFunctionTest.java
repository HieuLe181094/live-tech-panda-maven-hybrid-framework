package admin;

import commons.BaseTest;
import interfaces.admin.AdminDashboardPageUI;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.admin.AdminDashboardPO;
import pageObjects.admin.AdminHomePO;
import utilities.ConfigReader;

import java.util.List;

@Epic("Backend")
@Feature("Search Functionality")

public class SearchFunctionTest extends BaseTest {
    String adminUrl = ConfigReader.getAdminUrl();

    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(adminUrl, resolveBrowser());

        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminDashboardPage = adminHomePage.loginToAdmin();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();
    }


    @Story("Verify Search functionality")
    @Test
    public void TC_06_Verify_Search_functionality(){
        adminDashboardPage.clickToResetFilter();
        adminDashboardPage.searchByField("105696", "entity_id_from", "entity_id_to");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("105696"));
        adminDashboardPage.clickToResetFilter();

        adminDashboardPage.searchByField("Linda Thuy Pham", "name");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("Linda Thuy Pham"));
        adminDashboardPage.clickToResetFilter();

        adminDashboardPage.searchByField("nhi_1765718151035@example.com", "email");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("nhi_1765718151035@example.com"));
        adminDashboardPage.clickToResetFilter();

        adminDashboardPage.searchByField("03333333333", "Telephone");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("03333333333"));
        adminDashboardPage.clickToResetFilter();

        adminDashboardPage.searchByField("56000", "billing_postcode");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("56000"));
        adminDashboardPage.clickToResetFilter();

        adminDashboardPage.searchByCountry("Vietnam");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("Vietnam"));
        adminDashboardPage.clickToResetFilter();


        adminDashboardPage.searchByField("Da Nang", "billing_region");
        Assert.assertTrue(adminDashboardPage.getFirstRowText().contains("Da Nang"));
        adminDashboardPage.clickToResetFilter();

    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
