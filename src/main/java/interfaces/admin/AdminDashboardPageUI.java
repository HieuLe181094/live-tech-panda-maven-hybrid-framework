package interfaces.admin;

import java.net.PortUnreachableException;

public class AdminDashboardPageUI {
    public final static String MESSSAGE_POPUP_CLOSE_LINK = "xpath=//div[@class='message-popup-head']//a[@title='close']";

    public final static String EMAIL_SEARCH_TEXTBOX = "xpath=//input[@id='customerGrid_filter_email']";
    public final static String SEARCH_BUTTON = "xpath=//button[@title='Search']";
    public final static String LOADING_MASK = "xpath=//div[@id='loading-mask']";
    public final static String CUSTOMER_ROW_BY_NAME_AND_EMAIL = "xpath=//table[@id='customerGrid_table']/tbody/tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s']]";

    public final static String SELECT_OPTION_CHECKBOX = "xpath=//input[@class='massaction-checkbox']";
    public final static String ACTION_DROPDOWN = "id=customerGrid_massaction-select";
    public final static String SUBMIT_BUTTON = "xpath=//button[@title='Submit']";
    public final static String DELETE_ACCOUNT_SUCCESS_MESSAGE = "xpath=//ul[@class='messages']//span";
    public final static String NO_RECORD_MESSAGE = "xpath=//tbody//td[@class='empty-text a-center']";

    public final static String MENU_ITEM = "xpath=//ul[@id='nav']//a[span[normalize-space()='%s']]";

    public final static String RESET_FILTER_BUTTON = "xpath=//button[@title='Reset Filter']";
    public final static String FILTER_INPUT_BY_FIELD = "xpath=//input[@id='customerGrid_filter_%s']";
    public final static String COUNTRY_DROPDOWN = "xpath=//select[@id='customerGrid_filter_billing_country_id']";
    public final static String FIRST_ROW = "xpath=//table[@id='customerGrid_table']/tbody/tr[1]";

}
