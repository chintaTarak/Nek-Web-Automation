package pages;

import locators.LoginLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public LoginModal openLogin() {
        System.out.println("Attempting to find Login button...");
        WebElement btn;
        try {
            btn = wait.until(ExpectedConditions.elementToBeClickable(LoginLocators.LOGIN_BUTTON));
        } catch (TimeoutException e) {
            System.out.println("Login button not found with primary locator. Listing all buttons/links for debug:");
            for (WebElement element : driver.findElements(By.xpath("//button | //a"))) {
                String text = element.getText().trim();
                if (!text.isEmpty()) {
                    System.out.println("Element: " + element.getTagName() + " | Text: " + text + " | Visible: " + element.isDisplayed());
                }
            }
            throw e;
        }

        try {
            btn.click();
            System.out.println("Clicked login button");
        } catch (Exception e) {
            System.out.println("Normal click failed, trying JS click");
            js.executeScript("arguments[0].click();", btn);
        }
        safeSleep(1000);
        return new LoginModal(driver, wait);
    }
}