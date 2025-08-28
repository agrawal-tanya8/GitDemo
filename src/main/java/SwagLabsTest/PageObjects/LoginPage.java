package SwagLabsTest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SwagLabsTest.AbstractComponents.AbstractComponent;

public class LoginPage extends AbstractComponent {
	
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);  		
	}
	
	//PageFactory	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement userEmail;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement userPassword;
	
	@FindBy(xpath="//input[@id='login-button']")
	WebElement loginButton;
	
	@FindBy(css=" .error-message-container.error")
	WebElement loginError;	
	
	//Login URL
	public void loginURL()
	{
		driver.get("https://www.saucedemo.com/");
	}
	
	//Login Data
	public ProductCatalogue loginApp(String username, String password)
	{
		userEmail.sendKeys(username);
		userPassword.sendKeys(password);
		loginButton.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}
	
	//Error Message for incorrect username & password
	public String getLoginErrorMessage()
	{
		waitforWebElementtoAppear(loginError);
		return loginError.getText();
	}
}
