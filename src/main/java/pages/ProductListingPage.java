package pages;

import locators.ProductListingLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage extends BasePage {

    public ProductListingPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public ProductDetailPage openFirstProduct() {
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(ProductListingLocators.FIRST_PRODUCT_LINK));
        js.executeScript("arguments[0].click();", product);
        System.out.println("Opened first product from listing");
        return new ProductDetailPage(driver, wait);
    }

    public String getFirstProductActionText() {
        WebElement actionText = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductListingLocators.FIRST_PRODUCT_ACTION_TEXT));
        String text = actionText.getText().trim();
        System.out.println("First product action text: " + text);
        return text;
    }
}