package interfaces.admin;

import java.net.PortUnreachableException;

public class AllReviewsPageUI {
    public final static String REVIEW_ROW_BY_NICKNAME = "xpath= //input[@id='reviwGrid_filter_nickname']";
    public final static String SEARCH_BUTTON = "xpath=//button[@title='Search']";
    public final static String EDIT_BUTTON = "xpath=//tbody//a[text()='Edit']";

    public final static String EDIT_REVIEW_SUCCESS_MESSAGE = "xpath=//ul//li[@class='success-msg']";
}
