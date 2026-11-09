package interfaces.admin;

public class OrderPageUI {
    public final static String ACTION_DROPDOWN = "xpath=//form//select[@id='sales_order_grid_massaction-select']";
    public final static String ROW_CHECKBOXES = "xpath=//input[@class='massaction-checkbox']";
    public final static String STATUS_DROPDOWN = "xpath=//select[@id='sales_order_grid_filter_status']";

    public final static String SUBMIT_BUTTON = "xpath=//button[@title='Submit']";
    public final static String SEARCH_BUTTON = "xpath=//button[@title='Search']";

    public final static String INVOICE_ERROR_MESSAGE = "xpath=//ul//li[@class='error-msg']";

    public final static String VIEW_PER_PAGE_DROPDOWN = "xpath=//select[@name='limit']";
    public final static String ORDER_ROW = "xpath=//table[@id='sales_order_grid_table']/tbody/tr";

    public final static String SELECT_VISIBLE_LINK = "xpath=//td/a[text()='Select Visible']";
    public final static String UNSELECT_VISIBLE_LINK = "xpath=//td/a[text()='Unselect Visible']";
    public final static String ITEM_SELECTED_COUNT = "xpath=//strong[@id='sales_order_grid_massaction-count']";

}
