package Practicefiles;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class PracticeExtentReports {
	
	@Test
	public void createExtentReport() {
		
		WebDriver driver=new EdgeDriver();
		driver.get("https://dev-dash.janitri.in/");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		String file = ts.getScreenshotAs(OutputType.BASE64);
		
		
	
	ExtentSparkReporter spark=new ExtentSparkReporter("C:\\Users\\QSP\\eclipse-workspace-advanced\\CRMGUIFramework\\AdvanceReports\\REPORT.html");
	spark.config().setDocumentTitle("Extent Reports Practice");
	spark.config().setReportName("Akash");
	spark.config().setTheme(Theme.DARK);
	
     ExtentReports report=new ExtentReports();
     report.attachReporter(spark);
     report.setSystemInfo("OS", "WINDOWS");
     report.setSystemInfo("BROWSER", "CHROME-01");
     ExtentTest test = report.createTest("createExtentReport");
     
     test.log(Status.INFO,"CREATE");
     test.log(Status.INFO,"CONTACT");
     if("hdfc".equals("h3fc")) {
    	 test.log(Status.PASS, "CONTACT CREATED");
     }
     else {
    	 test.addScreenCaptureFromBase64String(file, "ErrorSc");
		test.log(Status.FAIL, "CONTACT NOT CREATED");
	}
	
     report.flush();
	}

}
