package admin;

import commons.BaseTest;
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
import pageObjects.admin.OrdersP0;
import utilities.ConfigReader;
@Epic("Backend")
@Feature("Pagination Functionality")
public class PaginationFunctionTest extends BaseTest {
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
        adminDashboardPage.openOrdersPage();
        ordersPage = PageGenerator.getPageInstance(OrdersP0.class, getDriver());
    }

    @DataProvider(name = "pageSize")
    public Object[][] pageSize(){
        return new Object[][] {{20}, {30}, {50}, {100}, {200}};
    }

    @Story("Verify Pagination functionality")
    @Test(dataProvider = "pageSize")
    public void TC_05_Verify_Pagination_functionality(int pageSize){
        ordersPage.selectViewPerPage(String.valueOf(pageSize));
        ordersPage.waitForRowCount(pageSize);
        Assert.assertEquals(ordersPage.getSelectedViewPage(),String.valueOf(pageSize));
        Assert.assertEquals(ordersPage.getRowCount(),pageSize);
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
