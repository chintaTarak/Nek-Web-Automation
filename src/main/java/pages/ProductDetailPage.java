package pages;

import locators.ProductDetailLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailPage extends BasePage {

    public ProductDetailPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public BagPage buyNow() {
        WebElement buyNow = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductDetailLocators.BUY_NOW_BTN));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", buyNow);
        safeSleep(500);
        js.executeScript("arguments[0].click();", buyNow);
        System.out.println("Clicked Buy Now");
        return new BagPage(driver, wait);
    }

    public String getProductPrice() {
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductDetailLocators.PRODUCT_PRICE));
        String price = priceElement.getText().trim();
        System.out.println("Product price: " + price);
        return price;
    }
}