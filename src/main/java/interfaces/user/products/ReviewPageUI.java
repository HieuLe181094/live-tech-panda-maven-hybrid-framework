package interfaces.user.products;

public class ReviewPageUI {
    public static final String DYNAMIC_QUALITY_RADIO_BY_VALUE = "xpath=//input[@id='Quality 1_%s']";

    public static final String THOUGHT_TEXTAREA = "xpath=//textarea[@id='review_field']";
    public static final String YOUR_REVIEW_TEXTBOX = "xpath=//input[@id='summary_field']";
    public static final String YOUR_NICKNAME_TEXTBOX = "xpath=//input[@id='nickname_field']";
    public static final String SUBMIT_REVIEW_BUTTON = "xpath=//button[@title='Submit Review']";

    public static final String QUALITY_ERROR_MESSAGE = "xpath=//div[@id='advice-validate-rating-validate_rating']";
    public static final String THOUGHT_ERROR_MESSAGE = "xpath=//div[@id='advice-required-entry-review_field']";
    public static final String YOUR_REVIEW_ERROR_MESSAGE = "xpath=//div[@id='advice-required-entry-summary_field']";
    public static final String YOUR_NAME_ERROR_MESSAGE = "xpath=//div[@id='advice-required-entry-nickname_field']";

    public static final String REVIEW_META_BY_NICKNAME =
            "xpath=//div[@id='customer-reviews']//span[@class='review-meta'][contains(normalize-space(),'Review by %s /')]";
}
