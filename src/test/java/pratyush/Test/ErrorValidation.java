package pratyush.Test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import pratyush.TestComponents.BaseTest;
import pratyush.pageobject.CheckOutPage;
import pratyush.pageobject.ConfirmationMessage;
import pratyush.pageobject.LandingPage;
import pratyush.pageobject.ProductCartPage;
import pratyush.pageobject.ProductCatalogue;

public class ErrorValidation extends BaseTest {
	
	
	@Test(groups= {"ErrorHandling"})
	
	public void ErrorValidationOfLoginPage() throws IOException, InterruptedException
	{
		// TODO Auto-generated method stub
	
//		String productName="ZARA COAT 3";
		landingPage.LoginApplication("Pratap007@gmail.com", "Prat@123");
		Assert.assertEquals("incorrect email  password",landingPage.getErrorMessage() );
		}
	@Test
	
	public void ErrorValidationOfCartProduct() throws IOException, InterruptedException
	{
		// TODO Auto-generated method stub
	
		String productName="ZARA COAT 3";
		ProductCatalogue productCataloge=landingPage.LoginApplication("Pratap007@gmail.com", "Pratap@123");
	    List<WebElement> products=productCataloge.getProductList();
	    productCataloge.addProductToCart(productName);
	    ProductCartPage productCartPage=productCataloge.goToCartPage();
	    Boolean  match = productCartPage.verifyProductDisplay("ZARA COAT 3");
		 }

}
