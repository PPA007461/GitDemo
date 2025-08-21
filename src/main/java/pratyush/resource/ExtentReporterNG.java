package pratyush.resource;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getExtentReport()
	{
       String path= System.getProperty("user.dir")+"\\report\\index.html";
		
		ExtentSparkReporter  reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("web automation result");
		reporter.config().setDocumentTitle("testing");
	    
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("tester", "pratyush");
		return extent;
		

	}

}
