package browserFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeHeadlessBrowserManager implements BrowserFactory{
    @Override
    public WebDriver getDriver(){
        EdgeOptions hedgeOptions = new EdgeOptions();
        hedgeOptions.addArguments("-headless");
        hedgeOptions.addArguments("window-size=1920x1080");
        return new EdgeDriver(hedgeOptions);
    }
}
