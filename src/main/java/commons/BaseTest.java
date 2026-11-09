package commons;

import browserFactory.*;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.Reporter;
import utilities.ConfigReader;

import java.util.Random;


public class BaseTest {
    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    // Tạo ngăn chứa
    private static final ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();
    // Lớp con và Page Object lấy driver qua hàm này
    protected WebDriver getDriver() {
        return threadDriver.get();
    }

    protected int generateFakenumber() {
        return new Random().nextInt(9999);
    }

    // Tạo hàm getBrowserDriver() từ package BrowserFactory
    // Hàm này có dùng Threadlocal để có thể thuc hiện paralell ở testng
    protected WebDriver getBrowserDriver(String url, String browserName) {
        if (threadDriver.get() != null) {
            closeBrowser();   // không để lại browser cũ khi mở browser mới
        }
        BrowserType browserType;
        try {
            browserType = BrowserType.valueOf(browserName.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BrowserNotSupportedException("Browser not supported: " + browserName);
        }

        WebDriver webDriver;
        switch (browserType) {
            case FIREFOX:
                webDriver = new FirefoxBrowserManager().getDriver();
                break;
            case HFIREFOX:
                webDriver = new FirefoxHeadlessBrowserManager().getDriver();
                break;
            case EDGE:
                webDriver = new EdgeBrowserManager().getDriver();
                break;
            case HEDGE:
                webDriver = new EdgeHeadlessBrowserManager().getDriver();
                break;
            case CHROME:
                webDriver = new ChromeBrowserManager().getDriver();
                break;
            case HCHROME:
                webDriver = new ChromeHeadlessBrowserManager().getDriver();
                break;
            case SAFARI:
                webDriver = new SafariBrowserManager().getDriver();
                break;
            default:
                throw new BrowserNotSupportedException("Browser not supported: " + browserName);
        }

        threadDriver.set(webDriver);

//        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalContains.LONG_TIME));
        webDriver.manage().window().maximize();
        webDriver.get(url);
        return webDriver;
    }

    protected String resolveBrowser() {
        ITestContext ctx = Reporter.getCurrentTestResult().getTestContext();
        String fromXml = ctx.getCurrentXmlTest().getParameter("browser");
        return (fromXml != null && !fromXml.isBlank()) ? fromXml : ConfigReader.getBrowser();
    }

    protected void closeBrowser() {
        WebDriver webDriver = threadDriver.get();
        if (webDriver == null) return;
        log.info("Closing driver: {}", webDriver);
        try {
            webDriver.manage().deleteAllCookies();
        } catch (Exception e) {
            log.warn("deleteAllCookies failed: {}", e.getMessage());
        } finally {
            webDriver.quit();
            threadDriver.remove();   // bắt buộc
        }
    }
}
