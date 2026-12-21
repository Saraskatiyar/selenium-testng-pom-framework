package pages;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class ProductDetailsPage {

	private WebDriver driver;
	private ElementUtils utils;

	@FindBy(xpath = "//a[@href='/products']")
	private WebElement products;

	@FindBy(xpath = "//a[@href='/product_details/1']")
	private WebElement viewProduct;

	@FindBy(css = "div.product-information h2")
	private WebElement name;

	@FindBy(xpath = "//div[@class='product-information']/p[contains(normalize-space(.),'Category:')]")
	private WebElement category;

	@FindBy(xpath = "//div[@class='product-information']//span[contains(normalize-space(.),'Rs. 500')]")
	private WebElement price;

	@FindBy(xpath = "//div[@class='product-information']/p[contains(normalize-space(.),'Availability:')]")
	private WebElement availability;

	@FindBy(xpath = "//div[@class='product-information']/p[contains(normalize-space(.),'Condition:')]")
	private WebElement condition;

	@FindBy(xpath = "//div[@class='product-information']/p[contains(normalize-space(.),'Brand:')]")
	private WebElement brand;

	public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.utils = new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}

	public void clickProduct() {
		utils.click(products);
		utils.waitForUrlContains("/products");
	}

	public void clickViewProduct() {
		utils.click(viewProduct);
		utils.waitForUrlContains("/product_details");
		utils.waitForVisible(name);
	}

	public Map<String, String> getProductDetails() {
		Map<String, String> details = new HashMap<>();
		details.put("Name", utils.getText(name));
		details.put("Category", utils.getText(category));
		details.put("Price", utils.getText(price));
		details.put("Availability", utils.getText(availability));
		details.put("Condition", utils.getText(condition));
		details.put("Brand", utils.getText(brand));
		return details;
	}
}
