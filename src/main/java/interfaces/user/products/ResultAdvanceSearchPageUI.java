package interfaces.user.products;

public class ResultAdvanceSearchPageUI {
    public static final String RESULT_MESSAGE = "xpath=//p[@class='advanced-search-amount']/strong[1]";
    public static final String PRODUCT_NAMES = "xpath=//ul[contains(@class,'products-grid')]//h2[@class='product-name']/a";
    public static final String PRODUCT_PRICES = "xpath=//ul[contains(@class,'products-grid')]//div[@class='price-box']//span[@class='price' and not(ancestor::p[@class='old-price'])]";
}
