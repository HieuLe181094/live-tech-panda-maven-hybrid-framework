package interfaces.user.products;

public class BasePageUI {
    public static final String ACCOUNT_MENU_AT_HEADER = "xpath=//a[@class='skip-link skip-account']";
    public static final String DYNAMIC_LINK_AT_ACCOUNT_MENU = "xpath=//div[@id='header-account']//a[@title='%s']";
    public static final String LOGIN_AT_ACCOUNT_MENU = "xpath=//div[@id='header-account']//a[@title='Log In']";

    // side bar
    public static final String DYNAMIC_SIDEBAR_LINK_BY_NAME = "xpath=//div[contains(@class,'block-account')]//a[normalize-space()='%s']";

    // DYNAMIC LINK BY PRODUCT NAME
    public static final String ADD_YOUR_REVIEW_LINK_BY_PRODUCT_NAME = "xpath=//div[@class='product-shop'][.//span[@class='h1'][text()='%s']]//p[@class='rating-links']/a[normalize-space()='Add Your Review']";


}
