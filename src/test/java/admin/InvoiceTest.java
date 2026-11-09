package admin;

import commons.BaseTest;
import commons.GlobalContains;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.admin.AdminDashboardPO;
import pageObjects.admin.AdminHomePO;
import pageObjects.admin.OrdersP0;
import utilities.ConfigReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Epic("Backend - BE")
@Feature("Invoice")
public class InvoiceTest extends BaseTest {
    AdminHomePO adminHomePage;
    AdminDashboardPO adminDashboardPage;
    OrdersP0 ordersPage;

    @BeforeClass
    public void beforeClass(){
        getBrowserDriver(ConfigReader.getAdminUrl(), resolveBrowser());
        adminHomePage = PageGenerator.getPageInstance(AdminHomePO.class, getDriver());
        adminDashboardPage = adminHomePage.loginToAdmin();
        adminDashboardPage.closeIncomingMessagePopupIfPresent();
    }
    public void cleanDownloadFolder() throws IOException {
        Path dir = Paths.get(System.getProperty("user.dir"), "downloads");
        Files.createDirectories(dir);
        try (Stream<Path> files = Files.list(dir)) {
            for (Path p : files.toList()) Files.deleteIfExists(p);
        }
    }

    @Test
    public void TC_01_Verify_invoice_can_be_printed(){
        adminDashboardPage.openOrdersPage();
        ordersPage = PageGenerator.getPageInstance(OrdersP0.class, getDriver());

        ordersPage.selectStatusFilterDropdown("Canceled");
        ordersPage.clickToSearchButton();

        ordersPage.selectAnyCheckbox();
        ordersPage.selectInActionDropdown("Print Invoices");
        ordersPage.clickToSubmitButton();
        Assert.assertEquals(ordersPage.getInvoiceErrorMessage(),"There are no printable documents related to selected orders.");

        ordersPage.selectStatusFilterDropdown("Complete");
        ordersPage.clickToSearchButton();

        ordersPage.selectAnyCheckbox();
        ordersPage.selectInActionDropdown("Print Invoices");
        ordersPage.clickToSubmitButton();

        Assert.assertTrue(ordersPage.isFileDownloaded(getDriver(), GlobalContains.DOWNLOAD_DIR, ".pdf"));
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
}
