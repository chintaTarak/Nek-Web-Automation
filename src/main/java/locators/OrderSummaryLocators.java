package locators;

import org.openqa.selenium.By;

public class OrderSummaryLocators {
    public static final By PLACE_ORDER_BTN = By.xpath("//*[@id='place-order']/button");
    public static final By NEXT_BTN = By.xpath("//button[normalize-space()='Next']");
    public static final By CONTINUE_ADDRESS_BTN = By.xpath("//*[@id='continue-to-address']/button");
    public static final By CONTINUE_BTN = By.xpath("//*[ @id='btn-continue-to-order-summary']/div/a");
    public static final By SEE_ALL_COUPONS_BTN = By.xpath("//*[@id='see-all-coupons']");
    public static final By COUPON_INPUT = By.xpath("//input[@placeholder='Enter Coupon Code' or @type='text']");
    public static final By APPLY_COUPON_BTN = By.xpath("//button[normalize-space()='Apply']");
    public static final By SELECT_COD_BTN = By.xpath("//button[contains(.,'COD') or contains(.,'Cash')]");
    public static final By PROCEED_TO_PAY_BTN = By.xpath("//button[.//span[contains(normalize-space(),'Proceed to pay')]]");
    public static final By CART_ITEMS = By.xpath("//div[starts-with(@id,'cart-item-')]");
    public static final By REMOVE_ITEM_BTN = By.xpath(".//img[@alt='close']");
    public static final By CART_TOTAL = By.xpath("//*[contains(text(),'₹')]");
    public static final By TOAST_MESSAGE = By.xpath("//*[contains(@class,'toast') or @aria-live]");

    private OrderSummaryLocators() {}
}