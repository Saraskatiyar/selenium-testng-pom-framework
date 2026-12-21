package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void initDriver(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--window-size=1920,1080");
			options.addArguments("--disable-notifications");

			boolean headless = Boolean.parseBoolean(
					System.getProperty("headless",
							new ConfigReader().getProperty("headless", "false")));
			if (headless) {
				options.addArguments("--headless=new");
				options.addArguments("--disable-gpu");
				options.addArguments("--no-sandbox");
			}

			driver.set(new ChromeDriver(options));
		} else {
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {
		WebDriver current = driver.get();
		if (current != null) {
			current.quit();
		}
		driver.remove();
	}
}
