package test;



import browserFactory.ChromeBrowserManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ChromeBrowserManagerTest {

    @Test
    public void verifyChromeBrowserCanBeInitialized() {

        WebDriver driver = null;

        try {
            ChromeBrowserManager chromeManager =
                    new ChromeBrowserManager();

            driver = chromeManager.getDriver();

            Assert.assertNotNull(driver,
                    "Chrome WebDriver should be initialized");

            driver.get("https://www.google.com");

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("google"),
                    "Google page should be opened"
            );

        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
