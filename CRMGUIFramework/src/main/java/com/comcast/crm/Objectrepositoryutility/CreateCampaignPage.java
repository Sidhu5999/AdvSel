
package com.comcast.crm.Objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	WebDriver driver;
	
	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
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
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement CloseMessageButton;
	
	
	public String createCampaignwithMandatory(String Campaignname,String Targetsize) throws Exception {
		CampaignName_Inp.sendKeys(Campaignname);
		TargetName_Inp.clear();
		TargetName_Inp.sendKeys(Targetsize);
		CreateCampaignButton.click();
        Thread.sleep(1000);
		String message=VerificationMessage.getText();
        Thread.sleep(1000);
		CloseMessageButton.click();
		return message;
    	}
	
	public String createCampaignwithClosedate(String Campaignname,String Targetsize,String ExpectedDate) throws InterruptedException {
		CampaignName_Inp.sendKeys(Campaignname);
		TargetName_Inp.clear();
		TargetName_Inp.sendKeys(Targetsize);
		ExpectedCloseDate_Inp.sendKeys(ExpectedDate);
		CreateCampaignButton.click();
        Thread.sleep(1000);
		String message=VerificationMessage.getText();
        Thread.sleep(1000);
		CloseMessageButton.click();
		return message;
	}
	
	
	
}
