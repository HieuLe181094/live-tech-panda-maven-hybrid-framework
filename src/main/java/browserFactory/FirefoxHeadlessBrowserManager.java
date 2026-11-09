package browserFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxHeadlessBrowserManager implements BrowserFactory{
    @Override
    public WebDriver getDriver(){
        FirefoxOptions hffOptions = new FirefoxOptions();
        hffOptions.addArguments("-headless");
        hffOptions.addArguments("window-size=1920x1080");
        return new FirefoxDriver(hffOptions);
    }
}
