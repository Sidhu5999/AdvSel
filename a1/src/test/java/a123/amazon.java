package a123;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(4000);
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		String parent = driver.getWindowHandle();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.id("twotabsearchtextbox"));
		element.sendKeys("Mobile Phones");
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		search.click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='a-expander-prompt']")).click();
		Thread.sleep(2000);
		//driver.executeScript("scroll(0,500)");
		driver.findElement(By.linkText("Xiaomi")).click();
		driver.executeScript("scroll(0,500)");
		driver.findElement(By.partialLinkText("Xiaomi 14 CIVI (Shadow Black, 12GB RAM, 512GB Storage")).click();
		Thread.sleep(2000);
		Set<String> child = driver.getWindowHandles();
	//	child.remove(parent);
		System.out.println(parent);
		for (String handle : child) {
			if(!(parent.equals(child))) {
				driver.switchTo().window(handle);
			}
		}

		// driver.close();
		driver.executeScript("scroll(0,500)");
		driver.findElement(By.xpath("(//input[@name='submit.add-to-cart'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("nav-cart-count")).click();
		Thread.sleep(2000);
	}

}
