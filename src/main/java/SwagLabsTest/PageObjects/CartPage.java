package SwagLabsTest.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SwagLabsTest.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@id='checkout']")
	WebElement checkoutButton;

	// click checkout button
	public CheckoutPage CheckoutLink() {
		checkoutButton.click();

		// checkout button will be redirected to the checkout Page
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		return checkoutPage;

	}

}
