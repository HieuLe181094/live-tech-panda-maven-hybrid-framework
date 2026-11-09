package interfaces.user.sidebar.user;

public class AccountDashboardPageUI {
    // HEADER - MESSAGE
    public static final String DASHBOARD_HEADER = "css=div.dashboard h1";


    // SITES
    public static final String MOBILE_MENU_SITE = "xpath=//div[@id='header-nav']//a[text()='Mobile']";
    public static final String TV_MENU_STIE = "xpath=//div[@id='header-nav']//a[text()='TV']";

    // MESSAGE
    public static final String WELCOME_MESSAGE  = "css=div.welcome-msg p.hello strong";
    public static final String REVIEW_SUCCESS_MESSAAGE = "xpath=//li[@class='success-msg']//span";
    public static final String UPDATE_INFOR_SUCCESS_MESSAGE = "xpath=//li[@class='success-msg']//span";

    // LINK
    public static final String ADVANCE_SEARCH_LINK = "xpath=//li[@class=' last']//a[@title='Advanced Search']";
    public static final String MY_WISHLIST_LINK = "xpath=//div[@class='block block-account']//a[text()='My Wishlist']";
}
