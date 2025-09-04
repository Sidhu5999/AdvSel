package com.crm.baseTest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.Objectrepositoryutility.HomePage;
import com.comcast.crm.Objectrepositoryutility.LoginPage;
import com.crm.generic.WebdriverUtility.WebDriverutility;
import com.crm.generic.fileutility.FileUtility;

public class BaseClass {
	
	public WebDriver driver=null;
	public FileUtility flib=new FileUtility();
	public WebDriverutility wd=new WebDriverutility();
	public ExtentSparkReporter spark=new ExtentSparkReporter("C:\\Users\\QSP\\eclipse-workspace-advanced\\CRMGUIFramework\\AdvanceReports\\REPORT.html");
    public ExtentReports report=new ExtentReports();


	@BeforeSuite (groups= {"smoke","regression"})
	public void configBS() {
		System.out.println("DataBase connectoin set");
	spark.config().setDocumentTitle("Extent Reports Practice");
	spark.config().setReportName("Akash");
	spark.config().setTheme(Theme.DARK);	
     report.attachReporter(spark);
     report.setSystemInfo("OS", "WINDOWS");
     report.setSystemInfo("BROWSER", "CHROME-01");
	}
	
	
	@Parameters("BROWSER")
	@BeforeClass(groups= {"smoke","regression"})
	public void configBC(String browser) throws Throwable {
					
	    String BROWSER = browser;
	    		//flib.getDataFromPropertiesFile("browser");
		if(BROWSER.equals("chrome")) {
			ChromeOptions opt=new ChromeOptions();
			opt=opt.addArguments("--disable-notifications");
			this.driver=new ChromeDriver(opt);
		}

		else if(BROWSER.equals("firefox")) {
			this.driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge")) {
			this.driver=new EdgeDriver();
			
		}
		driver.manage().window().maximize();
		wd.waitforPageToLoad(driver);	
	    }
	
	@BeforeMethod  (groups= {"smoke","regression"})
	public void configBM() throws Throwable {
       
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("username");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		WebDriverutility wd=new WebDriverutility();
		wd.waitforPageToLoad(driver);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		LoginPage login=new LoginPage(driver);
	    login.loginToapp(USERNAME, PASSWORD);
		
	}
	
	
	@AfterMethod (groups= {"smoke","regression"})
	public void cnfigAM() throws InterruptedException {
		HomePage home=new HomePage(driver);
		home.Logout(driver);
		
	}
	
	@AfterClass (groups= {"smoke","regression"})
	public void configAC() {
		System.out.println("After class executed");
		driver.quit();
	}
	
	
	@AfterSuite (groups= {"smoke","regression"})
	public void configAB() {
		System.out.println("DataBase connectoin revoked , status updated");
		  report.flush();
		
		
	}

}
