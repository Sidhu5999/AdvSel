package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Createorg_random_num {
	public static void main(String[] args) throws Exception {
		
		// Take common Data from Properties file 
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\Advance Selenium\\Commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		
		
		Random rnum=new Random();
		int intrum=rnum.nextInt(1000);
	
		
		String user=pobj.getProperty("username");
		String pass=pobj.getProperty("password");
		String url=pobj.getProperty("url");
		String brow=pobj.getProperty("browser");
	
		WebDriver driver=null;
		if(brow.equals("chrome")) {
			driver=new ChromeDriver();
		} 
		else if(brow.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(brow.equals("edge")) {
			driver=new EdgeDriver();
			
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		driver.findElement(By.xpath("//button[@type=\'submit\']")).click();
		
		
		// Take test case data from Excel sheet 
		FileInputStream tc=new FileInputStream("C:\\Users\\DELL\\Desktop\\excel\\testScriptdata2.xlsx");
		Workbook wb=WorkbookFactory.create(tc);
		Sheet sh=wb.getSheet("org");
		Row rw=sh.getRow(1);
		String cmp=rw.getCell(2).getStringCellValue()+intrum;
		String tgs=rw.getCell(3).toString();
		int n1=Integer.parseInt(tgs);
		
		//Click on Campaign module 
		driver.findElement(By.linkText("Campaigns")).click();
		//Click on create Campaign button
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		
		driver.findElement(By.name("campaignName")).sendKeys(cmp);
		if(n1>=1) {
			driver.findElement(By.name("targetSize")).sendKeys(tgs);
			driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
			System.out.println("Campaign has been successfully created");
		}
		else {
			System.out.println("Please give target size more than 1");
		}
		
		
		driver.close();
	}

}

