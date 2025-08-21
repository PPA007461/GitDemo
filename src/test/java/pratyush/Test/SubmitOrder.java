package pratyush.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pratyush.TestComponents.BaseTest;
import pratyush.pageobject.CheckOutPage;
import pratyush.pageobject.ConfirmationMessage;
import pratyush.pageobject.ProductCartPage;
import pratyush.pageobject.ProductCatalogue;
import pratyush.pageobject.ProductOrderPage;

public class SubmitOrder extends BaseTest {
//	String productName="ZARA COAT 3";
	
	@Test(dataProvider="getData")

	public void sumbitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		// TODO Auto-generated method stub
	
		
		ProductCatalogue productCataloge=landingPage.LoginApplication(input.get("email"),input.get("password"));
	    List<WebElement> products=productCataloge.getProductList();
	    productCataloge.addProductToCart(input.get("product"));
	    ProductCartPage productCartPage=productCataloge.goToCartPage();
	    Boolean  match = productCartPage.verifyProductDisplay(input.get("product"));
	    Assert.assertTrue(match);
	    CheckOutPage checkOutPage=productCartPage.goToCheckout();
	    
	    checkOutPage.SelectCountry("india");
	    ConfirmationMessage confirmationMessagePage=checkOutPage.SubmitOrder();
	    
	    String confirmMessage=confirmationMessagePage.getComfirmationMessage();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		 }
	
	@Test(dependsOnMethods= {"sumbitOrder"})
	public void OrderHistory()
	{
		String productName="ZARA COAT 3";
		ProductCatalogue productCataloge=landingPage.LoginApplication("Pratap007@gmail.com", "Pratap@123");
		ProductOrderPage orderPage= productCataloge.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		
	}
	
	

	
	@DataProvider
	public Object[][] getData() throws IOException
	{
//		HashMap<String,String> map= new HashMap<String,String>();
//		map.put("email","Pratap007@gmail.com" );
//		map.put("password", "Pratap@123");
//		map.put("product","ZARA COAT 3" );
//		
//		HashMap<String,String> map1= new HashMap<String,String>();
//		map1.put("email","Pratyusha@gmail.com" );
//		map1.put("password", "Pratyush@123");
//		map1.put("product","ADIDAS ORIGINAL" );
		 List<HashMap<String,String>>data= getjsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\pratyush\\data\\purchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
		
	}
	




