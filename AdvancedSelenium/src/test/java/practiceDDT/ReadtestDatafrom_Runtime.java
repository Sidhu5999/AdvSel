package practiceDDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ReadtestDatafrom_Runtime {

@Test
 public void seleniumTest() {
	String url=System.getProperty("url");
	String un=System.getProperty("username");
	String pw=System.getProperty("password");
	String brow=System.getProperty("browser");
	
	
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
	driver.findElement(By.name("username")).sendKeys(un);
	driver.findElement(By.name("password")).sendKeys(pw);
	driver.findElement(By.xpath("//button[@type=\'submit\']")).click();
	
	System.out.println("Env link is ===:-"+url);
	System.out.println("Username is ===:-"+un);
	System.out.println("Password is ===:-"+pw);
	System.out.println("Browser is ===:-"+brow);
	
	driver.close();
}


}
