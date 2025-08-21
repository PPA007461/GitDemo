package pratyush.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pratyush.pageobject.LandingPage;

public class BaseTest {
	WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException
	{
		//properties class
		Properties pro=new Properties();
		FileInputStream fis =new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\pratyush\\resource\\GlobleData.properties");
		pro.load(fis);
		String browserName=System.getProperty("broswer")!=null ? System.getProperty("broswer") :pro.getProperty("browser");
		
		if(browserName.equals("Chrome"))
		{
//			WebDriverManager.chromeDriver().setup();
			 driver=new ChromeDriver();
			
		}
		else if(browserName.equalsIgnoreCase("firfox"))
		{
			
//				WebDriverManager.chromeDriver().setup();
				 driver=new ChromeDriver();
				
		}
		else if (browserName.equalsIgnoreCase("edge"))
		{
//			WebDriverManager.chromeDriver().setup();
			 driver=new ChromeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	
	public String getScrenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file= new File(System.getProperty("user.dir")+"//report//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//report//"+testCaseName+".png";
		
	}
		
		public List<HashMap<String, String>> getjsonDataToMap(String FilePath) throws IOException
		{
			//json file covert in String format
			String jsonContent =FileUtils.readFileToString(new File(FilePath) );
			//String to HashMap
			ObjectMapper mapper = new ObjectMapper();
			List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() { });
			return data;
			
			// {map map}
			
			
		}
     
	@BeforeMethod(alwaysRun=true)
	public LandingPage LaunchApplication() throws IOException
	{
		driver=initializeDriver();
		 landingPage=new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		 driver.close();
	}
	
}
