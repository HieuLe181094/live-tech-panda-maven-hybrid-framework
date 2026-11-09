package interfaces.user.products;

import java.net.PortUnreachableException;

public class MobileMenuPageUI {
    public static final String SONY_EXPERIA_PRICE_IN_MOBILE_MENU = "xpath=//span[@id='product-price-1']//span[@class='price']";
    public static final String SONY_XPERIA_DETAIL_LINK = "xpath=//h2[@class='product-name']/a[text()='Sony Xperia']";
    public static final String ADD_TO_CART_BUTTON_SONY_XPERIA = "xpath=//h2[a[@title='Sony Xperia']]/following-sibling::div[@class='actions']/button";

    public static final String ADD_TO_COMPARE_SONY_XPERIA_LINK = "xpath=//a[@title='Sony Xperia']/ancestor::li[1]//a[@class='link-compare']";
    public static final String ADD_TO_COMPARE_IPHONE_LINK = "xpath=//a[@title='IPhone']/ancestor::li[1]//a[@class='link-compare']";
    public static final String COMPARE_BUTTON = "xpath=//button[@title='Compare']";
    public static final String PRODUCT_SUCCESS_MESSAGE = "xpath=//ul[@class='messages']//span";

}
