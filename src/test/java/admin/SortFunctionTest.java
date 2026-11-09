package admin;

import commons.BasePage;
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
import pageObjects.admin.InvoicesP0;
import utilities.ConfigReader;
import utilities.SortUtilts;

import java.util.List;
@Epic("Backend")
@Feature("Sort Function")
public class SortFunctionTest extends BaseTest {
    String adminUrl = ConfigReader.getAdminUrl();

    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;
    InvoicesP0 invoicesPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(adminUrl, resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminDashboardPage = adminHomePage.loginToAdmin();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();
        adminDashboardPage.openInvoicePage();
        invoicesPage = PageGenerator.getPageInstance(InvoicesP0.class, getDriver());
    }

    @DataProvider(name = "sortColumns")
    public Object[][] sortColumns() {
        return new Object[][] {
                {"Invoice #", SortUtilts.ColumnType.TEXT},
                {"Invoice Date", SortUtilts.ColumnType.DATE},
                {"Order #", SortUtilts.ColumnType.TEXT},
                {"Order Date", SortUtilts.ColumnType.DATE},
                {"Bill to Name", SortUtilts.ColumnType.TEXT},
                {"Amount", SortUtilts.ColumnType.AMOUNT}
        };
    }

    @Story("Verify Sort is working correctly")
    @Test(dataProvider = "sortColumns")
    public void TC_04_Verify_Sort_is_working_correctly(String columnName, SortUtilts.ColumnType type){
        // Lần 1
        invoicesPage.clickToColumnHeader(columnName);
        List<String> first = invoicesPage.getColumnValues(columnName);
        boolean firstAscending = SortUtilts.isSorted(first, type, true);
        boolean firstDescending = SortUtilts.isSorted(first, type, false);
        Assert.assertTrue(firstAscending || firstDescending, columnName + "không được sắp xếp sau lần click 1");

        // Lần 2 phải đảo chiều
        invoicesPage.clickToColumnHeader(columnName);
        List<String> second = invoicesPage.getColumnValues(columnName);
        Assert.assertTrue(SortUtilts.isSorted(second, type, !firstAscending),
                columnName + "không đảo chiều sau lần click 2");

    }

    @AfterClass
    public void afterClass(){
        closeBrowser();
    }
}
