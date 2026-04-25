package pages;

import locators.OrderSummaryLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSummaryPage extends BasePage {

    public OrderSummaryPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isPlaceOrderVisible() {
        return driver.findElements(OrderSummaryLocators.PLACE_ORDER_BTN).size() > 0;
    }

    public boolean isNextVisible() {
        return driver.findElements(OrderSummaryLocators.NEXT_BTN).size() > 0;
    }

    public boolean isContinueAddressVisible() {
        return driver.findElements(OrderSummaryLocators.CONTINUE_ADDRESS_BTN).size() > 0;
    }

    public void clickNext() {
        findAndClick(OrderSummaryLocators.NEXT_BTN);
    }

    public void clickContinueAddress() {
        findAndClick(OrderSummaryLocators.CONTINUE_ADDRESS_BTN);
    }

    public void placeOrder() {
        findAndClick(OrderSummaryLocators.PLACE_ORDER_BTN);
    }

    public void applyAndValidateCoupon(String couponCode) {
        System.out.println("Applying coupon: " + couponCode);
        findAndClick(OrderSummaryLocators.SEE_ALL_COUPONS_BTN);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(OrderSummaryLocators.COUPON_INPUT));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", input);
        js.executeScript("arguments[0].focus();", input);
        js.executeScript("arguments[0].value='';", input);

        for (char c : couponCode.toCharArray()) {
            js.executeScript(
                "arguments[0].value += arguments[1];" +
                "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                "arguments[0].dispatchEvent(new KeyboardEvent('keyup', {bubbles:true}));",
                input, String.valueOf(c)
            );
        }

        WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(OrderSummaryLocators.APPLY_COUPON_BTN));
        js.executeScript("arguments[0].click();", applyBtn);
        System.out.println("Coupon applied action triggered");
    }

    public int getCartTotalAmount() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(OrderSummaryLocators.CART_TOTAL)).getText();
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public By getProceedToPayBtn() {
        return OrderSummaryLocators.PROCEED_TO_PAY_BTN;
    }

    public void retryClick(By locator, int retries) {
        int count = 0;
        while (count < retries) {
            try {
                findAndClick(locator);
                return;
            } catch (Exception e) {
                count++;
                System.out.println("Retry click " + count + " for " + locator);
                if (count >= retries) throw e;
                safeSleep(1000);
            }
        }
    }

    public void clickProceedToPay() {
        System.out.println("Attempting Proceed to Pay...");
        try {
            WebElement payBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(OrderSummaryLocators.PROCEED_TO_PAY_BTN));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", payBtn);
            js.executeScript("arguments[0].click();", payBtn);

            // Toast check for failure
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
                WebElement toast = shortWait.until(ExpectedConditions.visibilityOfElementLocated(OrderSummaryLocators.TOAST_MESSAGE));
                throw new RuntimeException("Proceed to Pay blocked by toast: " + toast.getText());
            } catch (TimeoutException noToast) {
                System.out.println("Proceed to Pay successful (no toast)");
                return;
            }
        } catch (Exception e) {
            System.out.println("Proceed to Pay failed: " + e.getMessage());
            System.out.println("Navigating to cart to resolve issues...");
            driver.get("https://shopnek.com/cart");
            BagPage bag = new BagPage(driver, wait);
            bag.removeDuplicateProducts();
            
            driver.get("https://shopnek.com/cart/summary");
            findAndClick(OrderSummaryLocators.PROCEED_TO_PAY_BTN);
        }
    }
}