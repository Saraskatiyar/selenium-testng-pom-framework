package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import dataproviders.JsonDataProvider;
import listeners.RetryAnalyzer;
import pages.DownloadInvoicePage;
import pages.ProductCartPage;
import pages.ProductDetailsPage;

@Listeners(listeners.TestListener.class)
public class DownloadInvoiceTest extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = JsonDataProvider.class, retryAnalyzer = RetryAnalyzer.class)
	public void testDownloadInvoice(String username, String password) throws InterruptedException {

		doLogin(username, password);
		clearCart();

		ProductDetailsPage productDetail = new ProductDetailsPage(driver);
		ProductCartPage productCart = new ProductCartPage(driver);
		DownloadInvoicePage invoicePage = new DownloadInvoicePage(driver);

		productDetail.clickProduct();
		productDetail.clickViewProduct();
		productCart.enterQuantity("2");
		productCart.clickAddToCart();
		productCart.viewCart();

		String proceedBtn = "Proceed To Checkout";
		Assert.assertEquals(productCart.verifyProceedButton().trim(), proceedBtn);

		invoicePage.clickProceedToCheckout();
		invoicePage.enterComment("I purchased the product");
		invoicePage.clickPlaceOrder();
		invoicePage.enterPaymentDetails("Prabhat", "1234567890", "123", "03", "2030");
		invoicePage.clickPayAndConfirmOrder();
		invoicePage.clickDownloadBtn();

	}
}
