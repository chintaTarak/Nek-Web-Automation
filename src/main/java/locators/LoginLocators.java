package locators;

import org.openqa.selenium.By;

public class LoginLocators {
    public static final By LOGIN_BUTTON = By.xpath("/html/body/div[2]/nav/div[2]/div/div[1]/div/button | //button[contains(text(),'Login')] | //button[contains(text(),'Sign In')]");
    public static final By LOGIN_CONTAINER = By.xpath("//*[contains(@class,'modal') or contains(@class,'fixed') or contains(@class,'bottom') or contains(@class,'drawer')]");
    public static final By PHONE_INPUT = By.xpath("/html/body/div[3]/div[2]/section/div[2]/div/div[2]/div/div/div/input | //input[@type='tel' or @type='text' or @type='number' or contains(@placeholder,'phone') or contains(@placeholder,'Number')]");
    public static final By CONTINUE_BUTTON = By.xpath("//*[@id='_r_3o_']/div/div[2]/button | //button[contains(text(),'Continue') or contains(text(),'OTP') or contains(text(),'Get') or contains(text(),'Next') or @type='submit']");
    public static final By OTP_INPUT = By.xpath("/html/body/div[3]/div[2]/section/div[2]/div/div[2]/div[2]/div/div/input | //*[@id='react-aria5157996163-_r_8l_'] | //input[@type='number' or @type='tel' or @type='text' or @inputmode='numeric' or contains(@placeholder,'OTP') or contains(@id,'otp')]");
    public static final By LOGIN_SUCCESS_INDICATOR = By.xpath("//*[contains(@href,'account') or contains(text(),'Logout')]");

    private LoginLocators() {}
}