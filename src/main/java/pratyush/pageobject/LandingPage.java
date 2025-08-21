package pratyush.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pratyush.AbstractCompoents.AbstractComponet;

public class LandingPage extends AbstractComponet {
	WebDriver driver;
	
	public LandingPage(WebDriver driver) 
	{
	    super(driver);
		//intilazation code from this side 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	WebElement userEmail = driver.findElement(By.id("userEmail"));
	//PageFactory
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	@FindBy(id="login")
	WebElement summit;
	
	public ProductCatalogue LoginApplication(String email ,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		summit.click();
		ProductCatalogue productCataloge=new ProductCatalogue(driver);
		return productCataloge;
		
	}
	public WebElement getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		errorMessage.getText();
		return errorMessage;
		
	}
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
	

}
