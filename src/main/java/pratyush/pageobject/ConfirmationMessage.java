package pratyush.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pratyush.AbstractCompoents.AbstractComponet;

public class ConfirmationMessage extends AbstractComponet {
WebDriver driver;
	
	public ConfirmationMessage(WebDriver driver) 
	{
		super(driver);
		//intilazation code from this side 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".hero-primary")
	WebElement comfirmationMessage;

//	String confirmmsg=driver.findElement(By.cssSelector(".hero-primary")).getText();
	public String getComfirmationMessage()
	{
		return comfirmationMessage.getText();
		
	}
}
