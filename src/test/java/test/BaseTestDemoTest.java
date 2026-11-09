package test;

import commons.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utilities.ConfigReader;

public class BaseTestDemoTest extends BaseTest {
    @BeforeClass
    public void beforeClass() {
        getBrowserDriver(ConfigReader.getUserUrl(), ConfigReader.getBrowser());
    }

    @Test
    public void TC_01_Open_Browser_Success() {
        String title = getDriver().getTitle();
        System.out.println("Page title = " + title);
        Assert.assertTrue(title.contains("Home page"));
    }

    @Test
    public void TC_02_Fake_Number() {
        int number = generateFakenumber();
        System.out.println("Fake number = " + number);
        Assert.assertTrue(number >= 0 && number < 9999);
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        closeBrowser();
    }
}
