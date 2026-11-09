package browserFactory;

import browserFactory.BrowserFactory;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;

public class FirefoxBrowserManager implements BrowserFactory {
    @Override
    public WebDriver getDriver() {
        FirefoxOptions options = new FirefoxOptions();
        options.setAcceptInsecureCerts(true);
        options.addPreference("dom.security.https_first", false);
        options.addPreference("security.mixed_content.block_active_content", false);
        options.addPreference("security.warn_submit_secure_to_insecure", false);
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.ACCEPT);

        // Cấu hình download
        String downloadDir = System.getProperty("user.dir") + File.separator + "downloads";
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloadDir);
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf,application/octet-stream");
        options.addPreference("pdfjs.disabled", true);

        return new FirefoxDriver(options);
    }
}