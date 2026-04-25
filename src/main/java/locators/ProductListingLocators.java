package locators;

import org.openqa.selenium.By;

public class ProductListingLocators {
    public static final By FIRST_PRODUCT_LINK = By.xpath("(//a[contains(@href,'/products/')])[1]");
    public static final By VIEW_BUTTON = By.xpath("(//button[normalize-space()='View'])[1]");
    public static final By FIRST_PRODUCT_ACTION_TEXT = By.xpath("(//a[contains(@href,'/products/')])[1]//span | (//a[contains(@href,'/products/')])[1]//button");

    private ProductListingLocators() {}
}