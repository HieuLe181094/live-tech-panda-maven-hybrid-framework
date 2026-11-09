package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.practice.LoginPO;

import java.time.Duration;

public class LoginPoPracticFailTest {

    @Test
    public void loginWithPublicDemoAccount() {
        WebDriver driver = new ChromeDriver();
        try {
            LoginPO loginPage = new LoginPO(driver);
            loginPage.openPageUrl(driver, "https://the-internet.herokuapp.com/login");
            loginPage.enterToUsernameTextbox("tomsmith");
            loginPage.enterToPasswordTextbox("SuperSecretPassword!");
//            loginPage.clickToLoginButton();
            // Deliberately wrong locator for the lab: this test must fail
            loginPage.waitForElementClickable(driver, "xpath=//button[@id='no-such-button']");
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.urlContains("/secure"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/secure"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/secure"));
        } finally {
            driver.quit();
        }
    }
}
