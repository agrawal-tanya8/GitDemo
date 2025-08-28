package SwagLabsTest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import SwagLabsTest.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {

	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='inventory_item_name']")
	WebElement cartProductName;

	@FindBy(xpath = "//button[@id='finish']")
	WebElement FinishButton;

	// confirmation page
	public String ConfirmProductName(String productName) {
		// boolean confirmMessgae =
		cartProductName.getText().equals(productName);
		return productName;

	}

	// Finish button
	public ThankyouPage FinishLink() throws InterruptedException {
		
		FinishButton.click();
		Thread.sleep(5000);
		
		ThankyouPage thankyouPage = new ThankyouPage(driver);
		return thankyouPage;
				
	}

}
