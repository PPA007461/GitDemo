package pratyush.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pratyush.AbstractCompoents.AbstractComponet;

public class CheckOutPage extends AbstractComponet {
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) 
	{
		super(driver);
		//intilazation code from this side 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	
     @FindBy(xpath="//input[@placeholder='Select Country']")
     WebElement country;
     
     @FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
     WebElement selectedCountry;
     
     @FindBy(css=".action__submit")
     WebElement submit;
     By result=By.cssSelector(".ta-results");
     
     
     public void SelectCountry(String countryName)
     {
    	 Actions a=new Actions(driver);
		  a.sendKeys(country, countryName).build().perform();
		  waitForElementToAppear(result);
		  selectedCountry.click();
     }
     
     public ConfirmationMessage SubmitOrder()
     {
    	 submit.click();
    	 return new ConfirmationMessage(driver);
    	 
    	 
     }
     
	
	

}
