package locators;

import org.openqa.selenium.By;

public class ProductDetailLocators {
    public static final By BUY_NOW_BTN = By.xpath("//*[@id='pdp-buy-now']/button");
    public static final By ADD_TO_BAG_BTN = By.xpath("//*[starts-with(@id,'add-to-bag')]");
    public static final By PRODUCT_PRICE = By.xpath("//span[contains(@class,'price') or contains(text(),'₹')]");

    private ProductDetailLocators() {}
}