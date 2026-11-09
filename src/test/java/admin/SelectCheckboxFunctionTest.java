package admin;

import commons.BaseTest;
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
import pageObjects.admin.OrdersP0;
import utilities.ConfigReader;

@Epic("Backend")
@Feature("Select checkbox functionality")
public class SelectCheckboxFunctionTest extends BaseTest {
    String adminUrl = ConfigReader.getAdminUrl();

    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;
    OrdersP0 ordersPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(adminUrl, resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminDashboardPage = adminHomePage.loginToAdmin();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();
    }

    @Story("Verify Select checkbox functionality")
    @Test
    public void TC_07_Select_checkbox_functionality(){
        adminDashboardPage.openOrdersPage();
        ordersPage = PageGenerator.getPageInstance(OrdersP0.class, getDriver());

        int total = ordersPage.getRowCount();

        // Select Visible
        ordersPage.clickToSeclectVisibleLink();
        Assert.assertEquals(ordersPage.getItemsSelectedCount(), total);
        Assert.assertEquals(ordersPage.getCheckedCheckboxCount(), total);

        // Unselect Visible
        ordersPage.clickToUnselectVisibleLink();
        Assert.assertEquals(ordersPage.getItemsSelectedCount(), 0);
        Assert.assertEquals(ordersPage.getCheckedCheckboxCount(), 0);


    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
