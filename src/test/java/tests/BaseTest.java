package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

	protected WebDriver driver;
	protected final ConfigReader config = new ConfigReader();

	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver(config.getProperty("browser", "chrome"));
		driver = DriverFactory.getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

		String baseUrl = config.getProperty("baseUrl", "https://automationexercise.com/");
		openHomePageWithRetry(baseUrl);
	}

	private void openHomePageWithRetry(String baseUrl) {
		int maxAttempts = 5;
		for (int attempt = 1; attempt <= maxAttempts; attempt++) {
			System.out.println("Navigating to site (attempt " + attempt + "): " + baseUrl);
			driver.get(baseUrl);
			String pageSource = driver.getPageSource();
			if (pageSource != null && !pageSource.contains("under heavy load")
					&& !pageSource.contains("queue full")) {
				System.out.println("Page loaded.");
				return;
			}
			System.out.println("Automation Exercise is under heavy load, retrying...");
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		Assert.fail("Could not load " + baseUrl + " - site is still under heavy load.");
	}

	public void doLogin(String email, String password) {
		LoginPage login = new LoginPage(driver);
		login.clickLogin();
		login.enterEmail(email);
		login.enterPassword(password);
		login.clickSubmit();

		String expText = "Logout";
		Assert.assertEquals(login.verifyLogoutText().trim(), expText,
				"Login failed: Logout button not visible. Check the credentials in loginData.json / loginData.local.json");
	}

	protected void clearCart() {
		String baseUrl = config.getProperty("baseUrl", "https://automationexercise.com/");
		driver.get(baseUrl + "view_cart");
		for (int i = 0; i < 20; i++) {
			List<WebElement> deleteButtons = driver.findElements(By.cssSelector("a.cart_quantity_delete"));
			if (deleteButtons.isEmpty()) {
				break;
			}
			deleteButtons.get(0).click();
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
