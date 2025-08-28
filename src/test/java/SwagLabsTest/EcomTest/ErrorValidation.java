package SwagLabsTest.EcomTest;

import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import org.testng.Assert;
import org.testng.annotations.Test;

import SwagLabsTest.PageObjects.CartPage;
import SwagLabsTest.PageObjects.CheckoutPage;
import SwagLabsTest.PageObjects.ConfirmationPage;
import SwagLabsTest.PageObjects.ProductCatalogue;
import SwagLabsTest.TestComponents.BaseTest;

public class ErrorValidation extends BaseTest

{
	// Error for incorrect Username & Password on the Login Page
	@Test(groups = {"ErrorHandling"})
	public void LoginErrorValidation() {

		loginPage.loginApp("stadfdndard_user", "secret_sauce");
		Assert.assertEquals("Epic sadface: Username and password do not match any user in this service",
				loginPage.getLoginErrorMessage());

	}

	@Test
	public void ProductErrorValidation() {

		String productName = "Sauce Labs Bike Light";
		ProductCatalogue productCatalogue = loginPage.loginApp("standard_user", "secret_sauce");
		productCatalogue.addToCart(productName);
		CartPage cartPage = productCatalogue.cartLink();
		CheckoutPage checkoutPage = cartPage.CheckoutLink();
		checkoutPage.checkoutDetails("Shivam", "Goyal", "321001");
		ConfirmationPage confirmationPage = checkoutPage.ContinueLink();
		String confirmProductName = confirmationPage.ConfirmProductName("SauceABC Labs Bike Light");
		Assert.assertFalse(confirmProductName.equalsIgnoreCase(productName));
	}

}
