package interfaces.user.products;

public class CheckoutCartPageUI {
    public static final String DISCOUNT_CODES_TEXTBOX = "xpath=//input[@id='coupon_code']";
    public static final String APPLY_BUTTON = "xpath=//button[@title='Apply']";

    public static final String DISCOUNT_PRICE = "xpath=//td[contains(text(),'Discount')]/ancestor::tr//span[@class='price']";
    public static final String GRAND_TOTAL_PRICE = "xpath=//strong[normalize-space()='Grand Total']/ancestor::tr[1]//span[@class='price']";

    public static final String QTY_TEXTBOX = "xpath=//input[@class='input-text qty']";
    public static final String UPDATE_SHOPPING_CART_BUTTON = "xpath=//button[@title='Update Shopping Cart' and not(contains(@style,'hidden'))]";
    public static final String OVER_PRODUCT_ERROR_MESSAGE = "xpath=//li[@class='error-msg']//span";
    public static final String MAXIMUM_ERROR_MESSAGE = "xpath=//td[@class='product-cart-info']//p[@class='item-msg error']";
    public static final String EMPTY_CART_LINK = "xpath=//span[text()='Empty Cart']";
    public static final String EMPTY_CART_TITLE = "xpath=//div[@class='page-title']//h1";
    public static final String EMPTY_CART_MESSAGE = "xpath=//div[@class='cart-empty']//p[1]";
}
