package pratyush.pageobject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pratyush.AbstractCompoents.AbstractComponet;

public class ProductCartPage extends AbstractComponet {
	WebDriver driver;
	
	public ProductCartPage(WebDriver driver) 
	{
		super(driver);
		//intilazation code from this side 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".cartSection h3")
	List<WebElement> CartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement CheckoutEle;
//	 driver.findElement(By.cssSelector(".totalRow button")).click();

	
//	List<WebElement> CartProducts=driver.findElements(By.cssSelector(".cartSection h3"));
	public Boolean verifyProductDisplay(String productName)
	{
		Boolean match=CartProducts.stream().anyMatch(cartproduct->
		  cartproduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	public CheckOutPage goToCheckout()
	{
		CheckoutEle.click();
		return new CheckOutPage(driver);
		
		
	}

	
	

}
