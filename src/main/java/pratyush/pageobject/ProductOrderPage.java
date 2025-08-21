package pratyush.pageobject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pratyush.AbstractCompoents.AbstractComponet;

public class ProductOrderPage extends AbstractComponet {
	WebDriver driver;
	
	public ProductOrderPage(WebDriver driver) 
	{
		super(driver);
		//intilazation code from this side 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderProducts;
	

	
//	List<WebElement> CartProducts=driver.findElements(By.cssSelector(".cartSection h3"));
	public Boolean verifyOrderDisplay(String productName)
	{
		Boolean match=orderProducts.stream().anyMatch(cartproduct->
		  cartproduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}


	
	

}
