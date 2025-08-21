package pratyush.AbstractCompoents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pratyush.pageobject.ProductCartPage;
import pratyush.pageobject.ProductOrderPage;

public class AbstractComponet {

	WebDriver driver;
	
	public AbstractComponet(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(css="[routerlink*=cart]")
	WebElement Cartheadder;
	
	@FindBy(css="[routerlink*=myorders]")
	WebElement Orderpage;

	public void waitForElementToAppear(By FindBy)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	public void waitForWebElementToAppear(WebElement errorMessage)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated((By) errorMessage));
	}
	public ProductCartPage goToCartPage()
	{
		Cartheadder.click();
		ProductCartPage productCartPage=new ProductCartPage(driver);
		return productCartPage;
	}
	public ProductOrderPage goToOrderPage()
	{
		Orderpage.click();
		ProductOrderPage productOrderPage=new ProductOrderPage(driver);
		return productOrderPage;
	}
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(1000);
		//4 second wait
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
//		 wait.until(ExpectedConditions.invisibilityOf(ele));
		 
	}
	
}
