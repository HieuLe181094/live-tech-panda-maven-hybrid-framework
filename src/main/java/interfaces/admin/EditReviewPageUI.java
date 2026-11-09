package interfaces.admin;

public class EditReviewPageUI {
    public final static String DYNAMIC_QUANLITY_RADIO_BY_VALUE = "xpath=//tr[@class='odd last']//input[@id='Quality 1_%s']";
    public final static String SUMMARY_REVIEW_TEXTBOX = "xpath=//input[@id='title']";
    public final static String REVIEW_TEXTAREA = "xpath=//td[@class='value']//textarea[@id='detail']";
    public final static String STATUS_DROPDOWN = "xpath=//td[@class='value']//select[@id='status_id']";
    public final static String SAVE_REVIEW_BUTTON = "xpath=//div[@id='page:main-container']//button[@title='Save Review']";
}
