package tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import dataproviders.jsonDataProvider;
import listeners.RetryAnalyzer;
import listeners.TestListener;
import pages.ProductDetailsPage;

@Listeners(TestListener.class)
public class ProductDetailTest extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = jsonDataProvider.class, retryAnalyzer = RetryAnalyzer.class)
	public void testProductDetails(String email, String pwd) {

		doLogin(email, pwd);
		ProductDetailsPage pd = new ProductDetailsPage(driver);
		pd.clickProduct();
		pd.clickViewProduct();

		Map<String, String> actualDetails = pd.getProductDetails();
		Assert.assertTrue(actualDetails.get("Name").contains("Blue Top"), actualDetails.get("Name"));
		Assert.assertTrue(actualDetails.get("Category").contains("Category: Women > Tops"),
				actualDetails.get("Category"));
		Assert.assertTrue(actualDetails.get("Price").contains("Rs. 500"), actualDetails.get("Price"));
		Assert.assertTrue(actualDetails.get("Availability").contains("Availability: In Stock"),
				actualDetails.get("Availability"));
		Assert.assertTrue(actualDetails.get("Condition").contains("Condition: New"),
				actualDetails.get("Condition"));
		Assert.assertTrue(actualDetails.get("Brand").contains("Brand: Polo"), actualDetails.get("Brand"));
	}
}
