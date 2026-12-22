package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import dataproviders.JsonDataProvider;
import listeners.RetryAnalyzer;
import pages.ProductCartPage;
import pages.ProductDetailsPage;

@Listeners(listeners.TestListener.class)
public class ProductCartTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = JsonDataProvider.class, retryAnalyzer = RetryAnalyzer.class)
    public void testAddProductToCart(String username, String password) {

        doLogin(username, password);
        clearCart();

        ProductDetailsPage productDetail = new ProductDetailsPage(driver);
        ProductCartPage productCart = new ProductCartPage(driver);

        productDetail.clickProduct();
        productDetail.clickViewProduct();
        productCart.enterQuantity("2");
        productCart.clickAddToCart();
        productCart.viewCart();

        String actualQty = productCart.verifyQuantity();
        Assert.assertEquals(actualQty, "2", "Quantity mismatch");

        String proceedBtn = "Proceed To Checkout";
        Assert.assertEquals(productCart.verifyProceedButton().trim(), proceedBtn);
    }
}
