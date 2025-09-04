package a123;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
//import http://org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class flipkarttask_ {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
	//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//img[@alt='Mobiles']")).click();
		
		
		driver.findElement(By.xpath("//a[text()='iPhone 15']")).click();
		WebElement ele1=driver.findElement(By.xpath("//img[@src='https://rukminim2.flixcart.com/image/144/144/xif0q/mobile/h/d/9/-original-imagtc2qzgnnuhxh.jpeg?q=50']"));
		Actions action=new Actions(driver);
		
		//action.scrollToElement(ele1);
		Thread.sleep(3000);
		action.scrollByAmount(1000, 0);
		action.moveToElement(ele1);
		
		
		//Thread.sleep(3000);
		System.out.println("hi");
		//System.out.println(ele.getText());
		
//		List<WebElement> clrs = driver.findElements(By.xpath
//				("//span[text()='Apple iPhone 15 (Black, 128 GB)']/ancestor::div[3]/following-sibling::div[4]/descendant::ul[1]//li/div/div"));
//		
//		System.out.println("Available colors for iphone 15");
//	
//		for(WebElement allclrs : clrs) {
//			
//					String availclrs = allclrs.getText();
//					System.out.println(availclrs);
//						
//					if(!availclrs.isEmpty()) {
//						
//						System.out.println("Colors:" +availclrs);
//					}
//			
//		}
//		
//		
//		String price = driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 15')]/ancestor::div[1]/following-sibling::div[2]/div//div/div[1]")).getText();
//
//		System.out.println(price);
	//	driver.close();
	}

}
