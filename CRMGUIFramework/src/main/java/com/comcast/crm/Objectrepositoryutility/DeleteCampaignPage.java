package com.comcast.crm.Objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.crm.generic.WebdriverUtility.WebDriverutility;

public class DeleteCampaignPage {
	
	
	WebDriverutility wd=new WebDriverutility();
	public DeleteCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	String verficationmessage;
	
	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement SearchCampaign;
	
	@FindBy(xpath = "//input[@class='form-control']")
	private WebElement SearchCampaigText;
	
	@FindBy(xpath = "//i[@title='Delete']")
	private WebElement Deletebutton;
	
	@FindBy(xpath = "//input[@name='campaignName']")
	private WebElement CampaignName_Inp;
	
	@FindBy(xpath="//input[@name='targetSize']")
	private WebElement TargetName_Inp;
	
	@FindBy(xpath = "//input[@name='campaignStatus']")
	private WebElement CampaignStatus_Inp;
	
	@FindBy(xpath = "//input[@name='expectedCloseDate']")
	private WebElement ExpectedCloseDate_Inp;

	@FindBy(xpath = "//input[@name='targetAudience']")
	private WebElement TargetAudience_Inp;
	
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement Description_Inp;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement CreateCampaignButton;
	
	@FindBy(className  = "Toastify__toast-body")
	private WebElement VerificationMessage;
	
	@FindBy(className = "Toastify__toast-body")
	private WebElement DeleteMessage;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement CloseMessageButton;
	
	@FindBy(xpath="//input[@value='Delete']")
	private WebElement Delete;
	
	public String createCampaignwithMandatory(String Campaignname,String Targetsize) throws Exception {
		CampaignName_Inp.sendKeys(Campaignname);
		TargetName_Inp.clear();
		TargetName_Inp.sendKeys(Targetsize);
		CreateCampaignButton.click();
        Thread.sleep(1000);
        this.verficationmessage=VerificationMessage.getText();
        Thread.sleep(2000);
		CloseMessageButton.click();
		return verficationmessage;
    	}
	
	public String createCampaignwithClosedate(String Campaignname,String Targetsize,String ExpectedDate) throws InterruptedException {
		CampaignName_Inp.sendKeys(Campaignname);
		TargetName_Inp.clear();
		TargetName_Inp.sendKeys(Targetsize);
		ExpectedCloseDate_Inp.sendKeys(ExpectedDate);
		CreateCampaignButton.click();
        Thread.sleep(1000);
        this.verficationmessage=VerificationMessage.getText();
        Thread.sleep(1000);
		CloseMessageButton.click();
		return verficationmessage;
	}
	
	public String DeletCampaign(String Campaignname,WebDriver driver) throws InterruptedException {
		  
		driver.findElement(By.xpath("//td[text()='"+Campaignname+"']/..//i[@title='Delete']")).click();
		Delete.click();
		Thread.sleep(1000);
		String message=DeleteMessage.getText();
	    CloseMessageButton.click();
	    return message;
		//wd.select(SearchCampaign, "Search by Campaign Name");
		//SearchCampaigText.sendKeys();
	}
	
	
	
}
