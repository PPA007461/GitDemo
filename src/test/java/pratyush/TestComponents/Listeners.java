package pratyush.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pratyush.resource.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	
	ExtentTest test;
	ExtentReports extent= ExtentReporterNG.getExtentReport();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();
	
	   @Override
	    public void onTestStart(ITestResult result) {
	      test= extent.createTest(result.getMethod().getMethodName());
	      extentTest.get();//uniqeid 
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
//	        System.out.println("Test Passed: " + result.getName());
	    	extentTest.get().log(Status.PASS, "Test pass");
	    	
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
//	        System.out.println("Test Failed: " + result.getName());
	    	test.log(Status.FAIL, "Test fail");
	    	extentTest.get().fail(result.getThrowable());
	    	try {
				driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
//			} catch (IllegalAccessException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			} catch (NoSuchFieldException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			} catch (SecurityException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
			}
	    	//screenshot
	    	String filePath = null;
			try {
				filePath = getScrenshot(result.getMethod().getMethodName(),driver);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	    }
	    @Override
	    public void onTestSkipped(ITestResult result) {
//	        System.out.println("Test Skipped: " + result.getName());
	    }

	    @Override
	    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
//	        System.out.println("Test Failed But Within Success Percentage: " + result.getName());
	    }

	    @Override
	    public void onTestFailedWithTimeout(ITestResult result) {
//	        System.out.println("Test Failed Due to Timeout: " + result.getName());
	    }

	    @Override
	    public void onStart(ITestContext context) {
//	        System.out.println("Test Suite Started: " + context.getName());
	    }

	    @Override
	    public void onFinish(ITestContext context) {
//	        System.out.println("Test Suite Finished: " + context.getName());
	    	extent.flush();
	    }
	
}
