package SwagLabsTest.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import SwagLabsTest.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='inventory_item']")
	List<WebElement> products;

	By productlist = By.xpath("//div[@class='inventory_item']");

	By cartProduct = By.cssSelector(".btn_primary");

	//Wait time for all the products to appear on the page
	public List<WebElement> getProductList() {
		waitforElementtoAppear(productlist);
		return products;
	}

	//get the names of the products from the list by using Java Streams Filter
	public WebElement getProductByName(String productName) {
		WebElement prod = getProductList().stream().filter(product -> product
				.findElement(By.xpath(".//div[@class='inventory_item_name ']")).getText().equals(productName))
				.findFirst().orElse(null);

		return prod;
	}

	//Click on Add to cart
	public void addToCart(String productName) {
		WebElement prod = getProductByName(productName);
		prod.findElement(cartProduct).click();
	}

}
