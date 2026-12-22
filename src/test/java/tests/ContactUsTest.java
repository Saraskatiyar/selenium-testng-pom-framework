package tests;

import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import dataproviders.JsonDataProvider;
import listeners.RetryAnalyzer;
import pages.ContactUsPage;

@Listeners(listeners.TestListener.class)
public class ContactUsTest extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = JsonDataProvider.class, retryAnalyzer = RetryAnalyzer.class)
	public void testSubmitContactForm(String username, String password) {

		doLogin(username, password);
		ContactUsPage contactus = new ContactUsPage(driver);

		contactus.clickOnContactUs();
		contactus.enterDetails("Prabhat", "test@gmail.com", "TestSubject", "This is a test code");
		String uploadPath = Path.of(System.getProperty("user.dir"), "src", "test", "resources", "upload-sample.txt")
				.toString();
		contactus.clickUpload(uploadPath);
		contactus.clickOnSubmit();
		contactus.acceptTheAlert();

		String expectedText = "Success! Your details have been submitted successfully.";
		Assert.assertEquals(contactus.verifySuccessText(), expectedText);
	}
}
