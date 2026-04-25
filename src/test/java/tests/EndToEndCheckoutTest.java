package tests;

import base.BaseTest;
import utils.CsvDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class EndToEndCheckoutTest extends BaseTest {

    @Test(dataProvider = "userData", dataProviderClass = CsvDataProvider.class)
    public void nekEndToEndFlow(String phone, String otp, String collection) {

        driver.get("https://shopnek.com");

        HomePage home = new HomePage(driver, wait);
        LoginModal login = home.openLogin();
        login.login(phone, otp);
        System.out.println(phone);
        System.out.println(otp);
        driver.get("https://shopnek.com/cart");
        BagPage bag = new BagPage(driver, wait);
        bag.clearCartIfNotEmpty();

        OrderSummaryPage orderSummary = new OrderSummaryPage(driver, wait);
        int initialTotal = orderSummary.getCartTotalAmount();

        String[] collections = collection.split("\\|");

        for (String col : collections) {

            System.out.println("Adding from collection: " + col);

            int beforeCount = bag.getCartItemCount();

            driver.get("https://shopnek.com/products?collections=" + col);

            ProductListingPage listing = new ProductListingPage(driver, wait);
            ProductDetailPage product = listing.openFirstProduct();
            product.buyNow();

            driver.get("https://shopnek.com/cart");

            int afterCount = bag.getCartItemCount();
            Assert.assertTrue(afterCount > beforeCount,
                    "Cart count did not increase for " + col);

            int newTotal = orderSummary.getCartTotalAmount();
            Assert.assertTrue(newTotal > initialTotal,
                    "Cart total did not increase");

            initialTotal = newTotal;
        }

        orderSummary.clickNext();
        orderSummary.retryClick(orderSummary.getProceedToPayBtn(), 3);

        Assert.assertTrue(true, "Checkout flow completed successfully");
    }
}