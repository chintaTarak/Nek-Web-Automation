package pages;

import locators.OrderSummaryLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BagPage extends BasePage {

    public BagPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public int getCartItemCount() {
        int count = driver.findElements(OrderSummaryLocators.CART_ITEMS).size();
        System.out.println("Cart item count: " + count);
        return count;
    }

    public void clearCartIfNotEmpty() {
        List<WebElement> items = driver.findElements(OrderSummaryLocators.CART_ITEMS);
        if (items.isEmpty()) {
            System.out.println("Cart is already empty");
            return;
        }

        System.out.println("Clearing cart...");
        while (!driver.findElements(OrderSummaryLocators.CART_ITEMS).isEmpty()) {
            WebElement remove = driver.findElement(OrderSummaryLocators.REMOVE_ITEM_BTN);
            js.executeScript("arguments[0].click();", remove);
            safeSleep(1000); // Wait for React update
        }
        System.out.println("Cart cleared successfully");
    }

    public void removeDuplicateProducts() {
        System.out.println("Checking for duplicate SKUs...");
        List<WebElement> cartItems = driver.findElements(OrderSummaryLocators.CART_ITEMS);
        Map<String, List<WebElement>> skuMap = new HashMap<>();

        for (WebElement item : cartItems) {
            String id = item.getAttribute("id");
            if (id != null && id.startsWith("cart-item-")) {
                String sku = id.replace("cart-item-", "");
                skuMap.computeIfAbsent(sku, k -> new ArrayList<>()).add(item);
            }
        }

        for (Map.Entry<String, List<WebElement>> entry : skuMap.entrySet()) {
            List<WebElement> items = entry.getValue();
            if (items.size() > 1) {
                System.out.println("Found duplicate SKU: " + entry.getKey());
                for (int i = 1; i < items.size(); i++) {
                    WebElement removeBtn = items.get(i).findElement(OrderSummaryLocators.REMOVE_ITEM_BTN);
                    js.executeScript("arguments[0].click();", removeBtn);
                    safeSleep(1000);
                }
            }
        }
    }

    public OrderSummaryPage goToOrderSummary() {
        findAndClick(OrderSummaryLocators.NEXT_BTN);
        return new OrderSummaryPage(driver, wait);
    }
}