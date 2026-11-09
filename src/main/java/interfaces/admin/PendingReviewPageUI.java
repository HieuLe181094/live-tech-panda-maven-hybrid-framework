package interfaces.admin;

public class PendingReviewPageUI {
    public final static String ID_COLUMN_HEADER = "xpath=//table[@id='reviwGrid_table']//th//a[@name='review_id']";
    public final static String EDIT_LINK_BY_NICKNAME =
            "xpath=//table[@id='reviwGrid_table']/tbody/tr[td[5][normalize-space()='%s']]//a[normalize-space()='Edit']";
    // PendingReviewPageUI
    public final static String NICKNAME_FILTER_TEXTBOX = "xpath=//input[@id='reviwGrid_filter_nickname']";
    public final static String SEARCH_BUTTON = "xpath=//button[@title='Search']";
}