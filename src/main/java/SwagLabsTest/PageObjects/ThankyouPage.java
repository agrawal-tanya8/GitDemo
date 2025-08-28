package SwagLabsTest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import SwagLabsTest.AbstractComponents.AbstractComponent;

public class ThankyouPage extends AbstractComponent {

	WebDriver driver;

	public ThankyouPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".complete-header")
	WebElement ThankyouMessage;

	// Thankyou page
	public String ThankyouMessageConfirmation() {
		return ThankyouMessage.getText();
		
	}

}
