package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddressPage extends BasePage {

    private By nameInput = By.xpath("//input[@placeholder='Name']");
    private By phoneInput = By.xpath("//input[@placeholder='Contact Number']");
    private By addressInput = By.xpath("//textarea");
    private By pincodeInput = By.xpath("//input[@placeholder='Pincode']");
    private By saveBtn = By.xpath("//button[normalize-space()='Save Address']");

    public AddressPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public PaymentPage fillAddress(String name, String phone, String address, String pincode) {
        System.out.println("Filling address details...");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(pincodeInput).sendKeys(pincode);
        
        js.executeScript("arguments[0].click();", driver.findElement(saveBtn));
        System.out.println("Address saved");
        return new PaymentPage(driver, wait);
    }
}