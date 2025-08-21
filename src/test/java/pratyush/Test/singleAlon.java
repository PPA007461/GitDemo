package pratyush.Test;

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

import pratyush.pageobject.LandingPage;

public class singleAlon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String productName="ZARA COAT 3";
		driver.get("https://rahulshettyacademy.com/client");
		LandingPage landingPage=new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("Pratap007@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Pratap@123");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		 List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
		 
		WebElement prod=products.stream().filter(product->
		 product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElseThrow(null);
		 prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		 //ng-animating
		 wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		 
		 driver.findElement(By.cssSelector("[routerlink*=cart]")).click();
		 
		 
		 List<WebElement> CartProducts=driver.findElements(By.cssSelector(".cartSection h3"));
		 
		  Boolean match=CartProducts.stream().anyMatch(cartproduct->
		  cartproduct.getText().equalsIgnoreCase(productName));
		  Assert.assertTrue(match);
		  driver.findElement(By.cssSelector(".totalRow button")).click();
		  Actions a=new Actions(driver);
		  a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		  driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		  driver.findElement(By.cssSelector(".action__submit")).click();
		  
		  String confirmmsg=driver.findElement(By.cssSelector(".hero-primary")).getText();
		  Assert.assertTrue(confirmmsg.equalsIgnoreCase("Thankyou for the order."));
		  driver.close();
		  
		  
		 
		 
		

	}

}
