package com.comcast.crm.Objectrepositoryutility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.WebdriverUtility.WebDriverutility;

public class ProductPage extends WebDriverutility{
	
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(name = "productName")
	private WebElement Productname; 
	
	@FindBy(name="productCategory")
	private WebElement ProductCategory; 
	
	@FindBy(name="quantity")
	private WebElement Qunatity; 
	
	@FindBy(name="price")
	private WebElement Price;
	
	@FindBy(name="vendorId")
	private WebElement VendorId ;
	
	@FindBy(xpath="//button[text()='Add']")
	private WebElement Add;
	
	@FindBy(className  = "Toastify__toast-body")
	private WebElement VerificationMessage;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement CloseMessageButton;
	
	public void createProduct(String Productname,String Quantity, String Price,
			   String Cateogry,String Vendor) throws InterruptedException {
		this.Productname.sendKeys(Productname);
		select(ProductCategory, Cateogry);
		select(VendorId, Vendor);
		this.Qunatity.clear();
		this.Qunatity.sendKeys(Quantity);
		this.Price.clear();
		this.Price.sendKeys(Price);
		Thread.sleep(1000);
		Add.click();
		Thread.sleep(1000);
		System.out.println(VerificationMessage.getText());
        Thread.sleep(1000);
		CloseMessageButton.click();
		
		
	}

}
