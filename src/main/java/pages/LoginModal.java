package pages;

import locators.LoginLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginModal extends BasePage {

    public LoginModal(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void login(String phone, String otp) {

        System.out.println("Login started");

        // 1. Phone number
        WebElement phoneField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(LoginLocators.PHONE_INPUT)
        );
        phoneField.click();
        phoneField.clear();
        phoneField.sendKeys(phone);

        System.out.println("Phone entered");

        // 2. Click Get OTP
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(LoginLocators.CONTINUE_BUTTON)
        );
        continueBtn.click();

        System.out.println("Clicked Get OTP");
        try {
            Thread.sleep(2000); // 2 seconds wait
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // 3. Enter OTP
        WebElement otpField = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.OTP_INPUT)
        );
        otpField.click();
        otpField.sendKeys(otp);

        System.out.println("OTP entered");

        System.out.println("Login completed");
    }
}