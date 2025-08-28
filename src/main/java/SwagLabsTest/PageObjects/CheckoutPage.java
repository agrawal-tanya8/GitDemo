package SwagLabsTest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SwagLabsTest.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);  		
	}
	
    @FindBy(xpath="//input[@id='first-name']")
    private WebElement firstNameText;  
    
    @FindBy(xpath="//input[@id='last-name']")
    private WebElement lastNameText;
    
    @FindBy(xpath="//input[@id='postal-code']")
    private WebElement postalCodeText;
    
    @FindBy(xpath="//input[@id='continue']")
    private WebElement continueButton;
	  
    //Checkout Details
    public void checkoutDetails(String firstName,String lastName,String postalCode )
    {
    	
    	firstNameText.sendKeys(firstName);
    	lastNameText.sendKeys(lastName);
    	postalCodeText.sendKeys(postalCode);
    }
    
    //Continue button
    public ConfirmationPage ContinueLink()
    {
    	continueButton.click();
    	
    	//confirmationPage
    	ConfirmationPage confirmationPage = new ConfirmationPage(driver);
    	return confirmationPage;
    }
    
    
    
	
}
