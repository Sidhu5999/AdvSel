package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CreateOrg_using_xml {
	
	@Test
	public void createOrg(XmlTest test) throws FileNotFoundException, IOException, ParseException, Exception {
		
		// Step 1: Read data from JSon file 
				JSONParser parser=new JSONParser();
				Object obj=parser.parse(new FileReader("C:\\Users\\DELL\\Desktop\\excel\\cdata.json"));
				
				// Step 2: Change the Java Object into JSON file -- Down Casting 
				
				JSONObject  jobj=(JSONObject)obj;
				
				// Step 3: Get the Data and use them to create organization 
				String url=test.getParameter("url");
				String brow=test.getParameter("browser");
				String user=test.getParameter("username");
				String pass=test.getParameter("password");

				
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
				
				Random rnum=new Random();
				int intrum=rnum.nextInt(1000);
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
				String cmp=rw.getCell(2).getStringCellValue();
				String tgs=rw.getCell(3).toString()+intrum;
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
				System.out.println("Program executed successfully");
				driver.close();
		
	}

}
