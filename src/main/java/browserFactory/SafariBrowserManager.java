package browserFactory;

import commons.GlobalContains;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

public class SafariBrowserManager implements BrowserFactory {
    @Override
    public WebDriver getDriver(){
        if (GlobalContains.OS_NAME.contains("MAC")){
            throw new BrowserNotSupportedException("Safari is not supported" + GlobalContains.OS_NAME);
        }
        SafariOptions safariOptions = new SafariOptions();
        return new SafariDriver(safariOptions);
    }
}
