package SwagLabsTest.EcomTest;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import SwagLabsTest.PageObjects.CartPage;
import SwagLabsTest.PageObjects.CheckoutPage;
import SwagLabsTest.PageObjects.ConfirmationPage;
import SwagLabsTest.PageObjects.ProductCatalogue;
import SwagLabsTest.PageObjects.ThankyouPage;
import SwagLabsTest.TestComponents.BaseTest;

public class CartFlow extends BaseTest{
	
	String productName = "Sauce Labs Bike Light";

	@Test(dataProvider="getData", groups= {"Purchase"})
	
	public void CartFlow(HashMap<String,String> input) throws IOException, InterruptedException
	{
		
		//Login details
		//ProductCatalogue productCatalogue = loginPage.loginApp(email,password);
		ProductCatalogue productCatalogue = loginPage.loginApp(input.get("email"),input.get("password"));
		
		//Add product to cart
		//productCatalogue.addToCart(productName);
		productCatalogue.addToCart(input.get("product"));
		
		//Click on the cart link
		CartPage cartPage = productCatalogue.cartLink();
		
		//click on the checkout button
		CheckoutPage checkoutPage = cartPage.CheckoutLink();
		
		//Fill the checkout details
		checkoutPage.checkoutDetails("Tanya", "Agrawal", "328001");
		
		//Click on the continue link
		ConfirmationPage confirmationPage = checkoutPage.ContinueLink();
		
		//Check Product Name on the confirmation Page
		//String confirmProductName = confirmationPage.ConfirmProductName(productName);
		//Assert.assertTrue(confirmProductName.equalsIgnoreCase(productName));
		String confirmProductName = confirmationPage.ConfirmProductName(input.get("product"));
		Assert.assertTrue(confirmProductName.equalsIgnoreCase(input.get("product")));
		
		//ThankyouPage
		ThankyouPage thankyouPage = confirmationPage.FinishLink();
		
		String confirmMessage = thankyouPage.ThankyouMessageConfirmation();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thank you for your order!"));		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	
	{
		//return new Object[][] {{"standard_user","secret_sauce","Sauce Labs Bike Light"},{"performance_glitch_user","secret_sauce","Sauce Labs Onesie"}};
	
		//we will use hashmap here instead of the above way
		
	/*	HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "standard_user");
		map.put("password", "secret_sauce");
		map.put("product", "Sauce Labs Bike Light");
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "performance_glitch_user");
		map1.put("password", "secret_sauce");
		map1.put("product", "Sauce Labs Onesie");
	*/	
		List<HashMap<String,String>> data = getJsonData(System.getProperty("user.dir")+"//src//test//java//SwagLabsTest//TestData//PurchaseOrder.json");
		
		 return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}
	
}
