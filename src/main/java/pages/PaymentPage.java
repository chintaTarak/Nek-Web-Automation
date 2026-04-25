package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage extends BasePage {

    private By upiInput = By.xpath("//*[@id='upi-collect-input']");
    private By upiVerifyBtn = By.xpath("//*[@id='upi-collect-verify']");
    private By proceedBtn = By.xpath("//*[@id='proceed-btn']");
    
    private By paymentSuccessText = By.xpath("//*[contains(text(),'Payment Successful') or contains(text(),'Order Placed')]");
    private By paymentFailedText = By.xpath("//*[contains(text(),'Payment Failed') or contains(text(),'Cancelled')]");

    public PaymentPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void enterUpiId(String upiId) {
        System.out.println("Entering UPI ID: " + upiId);
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(upiInput));
        js.executeScript("arguments[0].value=arguments[1];" + "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));", input, upiId);

        findAndClick(upiVerifyBtn);
        findAndClick(proceedBtn);
    }

    public String waitForPaymentResult(Duration maxWait) {
        System.out.println("Waiting for payment outcome...");
        long endTime = System.currentTimeMillis() + maxWait.toMillis();

        while (System.currentTimeMillis() < endTime) {
            if (driver.findElements(paymentSuccessText).size() > 0) return "SUCCESS";
            if (driver.findElements(paymentFailedText).size() > 0) return "FAILED";
            safeSleep(1000);
        }
        return "TIMEOUT";
    }
}