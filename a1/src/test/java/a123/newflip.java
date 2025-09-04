package a123;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class newflip {

	public static void main(String[] args) throws InterruptedException {		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();	
	//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//img[@alt='Mobiles']")).click();
		driver.findElement(By.xpath("//a[text()='iPhone 15']")).click();
		
		//Thread.sleep(3000);
		List<WebElement> clrs = driver.findElements(By.xpath("//span[text()='Apple iPhone 15 (Black, 128 GB)']/ancestor::div[3]/following-sibling::div[4]/descendant::ul[1]//li"));
		System.out.println("Available colors for iphone 15");
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 450);
		for(WebElement allclrs : clrs) {
			action.moveToElement(allclrs).perform();
			Thread.sleep(4000);
		    System.out.println(driver.findElement(By.xpath("//div[@class='V3Zflw QX54-Q E1E-3Z']")).getText());					
		}
		String price = driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 15')]/ancestor::div[1]/following-sibling::div[3]/div/div/div[1]")).getText();

		System.out.println(price);
	}
	
}
