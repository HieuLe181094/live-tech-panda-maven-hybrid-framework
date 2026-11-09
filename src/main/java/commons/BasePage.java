package commons;

import interfaces.admin.AllReviewsPageUI;
import interfaces.user.products.BasePageUI;
import interfaces.user.products.SamSungDetailPageUI;
import interfaces.user.sidebar.user.AccountDashboardPageUI;
import io.qameta.allure.Step;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.PageGenerator;
import pageObjects.user.products.MobileMenuPO;
import pageObjects.user.products.SamSungDetailsPO;
import pageObjects.user.products.TVMenuPO;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.io.File;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPageUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public void backToPage(WebDriver driver){
        driver.navigate().back();
    }

    public String getCurrentUrl(WebDriver driver) {
        return driver.getCurrentUrl();
    }

    public By getByLocator(String locator) {
        if (locator == null || locator.isEmpty()) {
            throw new RuntimeException("Locator type cannot be empty");
        }
        switch (locator.split("=")[0].toLowerCase()) {
            case "id":
                return By.id(locator.substring(3));
            case "name":
                return By.name(locator.substring(5));
            case "class":
                return By.className(locator.substring(6));
            case "xpath":
                return By.xpath(locator.substring(6));
            case "css":
                return By.cssSelector(locator.substring(4));
            default:
                throw new RuntimeException("Locator is not support.");
        }
    }

    public String castLocator(String locator, String... restParam) {
        for (String param : restParam) {
            locator = locator.replaceFirst("%s", Matcher.quoteReplacement(param));
        }
        return locator;
    }

    public WebElement getWebElement(WebDriver driver, String locator) {
        return driver.findElement(getByLocator(locator));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator) {
        return driver.findElements(getByLocator(locator));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator, String... restParam) {
        return driver.findElements(getByLocator(castLocator(locator, restParam)));
    }

    public Dimension getElementSize(WebDriver driver, String locator){
        return getWebElement(driver, locator).getSize();
    }

    public int getListElementSize(WebDriver driver, String locator, String... restParam){
        return getListElement(driver, castLocator(locator, restParam)).size();
    }

    public void clickToElement(WebDriver driver, String locator) {
        driver.findElement(getByLocator(locator)).click();
    }

    public void clickToElement(WebDriver driver, String locator, String... restParam) {
        WebElement element = driver.findElement(getByLocator(castLocator(locator, restParam)));
        element.click();
    }

    public void clickToElementByJS(WebDriver driver, String locator, String... restParam) {
        WebElement element = driver.findElement(getByLocator(castLocator(locator, restParam)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void waitAndClickToElement(WebDriver driver, String locator) {
        waitForElementClickable(driver, locator).click();
    }

    public void waitAndClickToElement(WebDriver driver, String locator, String... restParam) {
        waitForElementClickable(driver, castLocator(locator, restParam)).click();
    }

    public void sendKeysToElement(WebDriver driver, String locator, String valueToSend) {
        WebElement element = driver.findElement(getByLocator(locator));
        element.clear();
        element.sendKeys(valueToSend);
    }

    public void sendKeysToElement(WebDriver driver, String locator, String valueToSend, String... restParam) {
        WebElement element = driver.findElement(getByLocator(castLocator(locator, restParam)));
        element.clear();
        element.sendKeys(valueToSend);
    }

    public String getElementText(WebDriver driver, String locator) {
        return driver.findElement(getByLocator(locator)).getText();
    }


    public String getElementText(WebDriver driver, String locator, String... restParam) {
        return driver.findElement(getByLocator(castLocator(locator, restParam))).getText();
    }

    public List<String> getListElementText(WebDriver driver, String locator){
        List<WebElement> elements = getListElement(driver, locator);
        List<String> texts = new ArrayList<>();
        for (WebElement element: elements){
            texts.add(element.getText().trim());
        }
        return texts;
    }

    public List<String> getListElementText(WebDriver driver, String locator, String... restParam){
        List<WebElement> elements = getListElement(driver, castLocator(locator, restParam));
        List<String> texts = new ArrayList<>();
        for (WebElement element: elements){
            texts.add(element.getText().trim());
        }
        return texts;
    }

    public String getElementAttribute(WebDriver driver, String locator, String attributeName) {
        return driver.findElement(getByLocator(locator)).getAttribute(attributeName);
    }

    public String getElementAttribute(WebDriver driver, String locator, String attributeName, String... restParam) {
        return driver.findElement(getByLocator(castLocator(locator, restParam))).getAttribute(attributeName);
    }

    public List<WebElement> waitForListElementVisible(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(locator)));
    }

    public List<WebElement> waitForListElementVisible(WebDriver driver, String locator, String... restParam){
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(castLocator(locator, restParam))));
    }

    public boolean isElementDisplayed(WebDriver driver, String locator, String... restParam) {
        List<WebElement> elements = getListElement(driver, locator, restParam);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
        //return getWebElement(driver, castLocator(locator, restParam)).isDisplayed();
    }

    public boolean isElementDisplayed(WebDriver driver, String locator) {
        List<WebElement> elements = getListElement(driver, locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    public boolean isElementEnabled(WebDriver driver, String locator) {
        return getWebElement(driver, locator).isEnabled();
    }

    public void selectItemDropdown(WebDriver driver, String locator, String textItem) {
        new Select(getWebElement(driver, locator)).selectByVisibleText(textItem);
    }

    public void selectItemDropdown(WebDriver driver, String locator, String textItem, String... restParam) {
        new Select(getWebElement(driver, castLocator(locator, restParam))).selectByVisibleText(textItem);
    }

    public String getSelectItemInDropdown(WebDriver driver, String locator) {
        return new Select(getWebElement(driver, locator)).getFirstSelectedOption().getText();
    }

    public String getSelectItemInDropdown(WebDriver driver, String locator, String... restParam) {
        return new Select(getWebElement(driver, castLocator(locator, restParam))).getFirstSelectedOption().getText();
    }

    public WebElement waitForElementVisible(WebDriver driver, String locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    public WebElement waitForElementVisible(WebDriver driver, String locator, String... restParam) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.visibilityOfElementLocated(getByLocator(castLocator(locator, restParam))));
    }

    public boolean waitForElementInvisible(WebDriver driver, String locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until((ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator))));
    }

    public boolean waitForElementInvisible(WebDriver driver, String locator, String... restParam) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(castLocator(locator, restParam))));
    }

    public boolean waitForListElementInvisible(WebDriver driver, String locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.invisibilityOfAllElements(getListElement(driver, locator)));
    }

    public WebElement waitForElementClickable(WebDriver driver, String locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    public WebElement waitForElementClickable(WebDriver driver, String locator, String... restParam) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.elementToBeClickable(getByLocator(castLocator(locator, restParam))));
    }

    public boolean waitForElementSelected(WebDriver driver, String locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.elementToBeSelected(getByLocator(locator)));
    }

    public boolean waitForElementSelected(WebDriver driver, String locator, String... restParam) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.elementToBeSelected(getByLocator(castLocator(locator, restParam))));
    }

    public void checkToCheckboxRadio(WebDriver driver, String locator) {
        if (!getWebElement(driver, locator).isSelected()) {
            getWebElement(driver, locator).click();
        }
    }

    public void checkToCheckboxRadio(WebDriver driver, String locator, String... restParam){
        if (!getWebElement(driver, castLocator(locator, restParam)).isSelected()){
            getWebElement(driver, castLocator(locator, restParam)).click();
        }
    }

    public void uncheckToCheckboxRadio(WebDriver driver, String locator) {
        if (getWebElement(driver, locator).isSelected()){
            getWebElement(driver, locator).click();
        }
    }

    public void uncheckToCheckboxRadio(WebDriver driver, String locator, String... restParam){
        if (getWebElement(driver, castLocator(locator, restParam)).isSelected()){
            getWebElement(driver, castLocator(locator, restParam)).click();
        }
    }

    public void scrollToElement(WebDriver driver, String locator) {
        new Actions(driver).scrollToElement(getWebElement(driver, locator)).perform();
    }

    public void scrollToElement(WebDriver driver, String locator, String... restParam) {
        new Actions(driver).scrollToElement(getWebElement(driver, castLocator(locator, restParam))).perform();
    }

    public void hoverToElement(WebDriver driver, String locator) {
        new Actions(driver).moveToElement(getWebElement(driver, locator)).perform();
    }

    public void hoverToElement(WebDriver driver, String locator, String... restParam) {
        new Actions(driver).moveToElement(getWebElement(driver, castLocator(locator, restParam))).perform();
    }

    public void clickToAccountAtHeader() {
        waitForElementClickable(driver, BasePageUI.ACCOUNT_MENU_AT_HEADER);
        clickToElement(driver, BasePageUI.ACCOUNT_MENU_AT_HEADER);
    }

    public boolean isMyAccountDisplayed() {
        return isElementDisplayed(driver, BasePageUI.ACCOUNT_MENU_AT_HEADER);
    }

    public void clickToLinkAtHeader(String linkName) {
        waitForElementClickable(driver, BasePageUI.DYNAMIC_LINK_AT_ACCOUNT_MENU, linkName);
        clickToElement(driver, BasePageUI.DYNAMIC_LINK_AT_ACCOUNT_MENU, linkName);
    }

    public void waitForNumberOfElements(WebDriver driver, String locator, int expected, String... restParam){
        new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.numberOfElementsToBe(getByLocator(castLocator(locator, restParam)), expected));
    }

    // Alert for Firefox browser
    public Alert waitForAlertPresence(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.alertIsPresent());
    }

    public void acceptAlert(WebDriver driver) {
        waitForAlertPresence(driver).accept();
    }

    public void acceptAlertIfPresent(WebDriver driver) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.alertIsPresent()).accept();
        } catch (TimeoutException ignored) {
        }
    }

    public void cancelAlert(WebDriver driver) {
        waitForAlertPresence(driver).dismiss();
    }

    public String getAlertText(WebDriver driver) {
        return waitForAlertPresence(driver).getText();
    }


    public void openSideBar(String pageName) {
        waitAndClickToElement(driver, BasePageUI.DYNAMIC_SIDEBAR_LINK_BY_NAME, pageName);
    }

    public void switchWindowByTitle(String expectedTitle) {
        // Lấy hết toàn bộ ID của window/tab
        Set<String> allWindowIDs = driver.getWindowHandles();

        // Dùng vòng lặp duyệt qua từng ID
        for (String id : allWindowIDs) {
            // Mỗi lần duyệt sẽ cho nó switch vào trước
            driver.switchTo().window(id);
            // Get ra Title của window/tab hiện tại
            String pageTitle = driver.getTitle();
            // Kiểm tra Title
            if (pageTitle.equals(expectedTitle)) {
                break;
            }
        }
    }

    // Chỉ đúng với 2 Tab/ Windown
    public void switchWindowByID(String windowID) {
        // Lấy ra hết tất cả các ID của window/tab hiện tại
        Set<String> allWindowIDs = driver.getWindowHandles();

        // Dùng vòng lặp để duyệt qua từng ID một
        for (String id: allWindowIDs){
            // Kiểm tra điều kiện: nếu mà ID nào khác với ID mong đợi thì switch qua
            if (!id.equals(windowID)){
                driver.switchTo().window(id);
            }
        }
    }

    // loading-mask
    public void waitForLoadingMaskInvisible(WebDriver driver){
        new WebDriverWait( driver, Duration.ofSeconds(GlobalContains.LONG_TIME))
                .until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(interfaces.admin.BasePageUI.LOADING_MASK)));
    }

    // download file
    public boolean isFileDownloaded(WebDriver driver, String dirPath, String extension) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
                File[] files = new File(dirPath).listFiles((dir, name) -> name.toLowerCase().endsWith(extension));
                File[] partial = new File(dirPath).listFiles((dir, name) -> name.endsWith(".part"));
                return files != null && files.length > 0 && files[0].length() > 0
                        && (partial == null || partial.length == 0);
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Common method dùng khi user chưa login
    @Step("Click on Mobile Menu")
    public MobileMenuPO clickToMobileMenu() {
        waitAndClickToElement(driver, AccountDashboardPageUI.MOBILE_MENU_SITE);
        return PageGenerator.getPageInstance(MobileMenuPO.class, driver);
    }

    @Step("Click on TIVI Menu")
    public TVMenuPO clickToTiviMenu() {
        waitAndClickToElement(driver, AccountDashboardPageUI.TV_MENU_STIE);
        return PageGenerator.getPageInstance(TVMenuPO.class, driver);
    }

    @Step("Get a Review success message")
    public String getReviewSuccessMessage() {
        waitForElementVisible(driver, AccountDashboardPageUI.REVIEW_SUCCESS_MESSAAGE);
        return getElementText(driver, AccountDashboardPageUI.REVIEW_SUCCESS_MESSAAGE);
    }

    @Step("Get a Edit review success message")
    public String getEditReviewSuccessMesssage() {
        waitForElementVisible(driver, AllReviewsPageUI.EDIT_REVIEW_SUCCESS_MESSAGE);
        return getElementText(driver, AllReviewsPageUI.EDIT_REVIEW_SUCCESS_MESSAGE);
    }

    @Step("Cick on Add To Review Link")
    public void clickToAddReviewLinkByProductName(String productName) {
        waitForElementClickable(driver, BasePageUI.ADD_YOUR_REVIEW_LINK_BY_PRODUCT_NAME, productName);
        clickToElement(driver, BasePageUI.ADD_YOUR_REVIEW_LINK_BY_PRODUCT_NAME, productName);
    }
}

