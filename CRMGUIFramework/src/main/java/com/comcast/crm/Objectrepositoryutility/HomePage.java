package com.comcast.crm.Objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.WebdriverUtility.WebDriverutility;
	
public class HomePage extends WebDriverutility  {
		

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	
	}
	@FindBy(linkText = "Campaigns")
	private WebElement campaignbutton;
	
	@FindBy(linkText = "Contacts")
	private WebElement Contactsbutton;
	
	@FindBy(linkText = "Leads")
	private WebElement LeadButton;
	
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunities;

	@FindBy(linkText = "Products")
	private WebElement ProductsButton;
	
	@FindBy(linkText = "Quotes")
	private WebElement QuotesButton;
	
	@FindBy(linkText = "Purchase Order")
	private WebElement PurchaseButton;
	
	@FindBy(linkText = "Sales Order")
	private WebElement SalesButton;
	
	@FindBy(xpath = "//li[text()='Admin Console']")
	private WebElement Admin_consoleButton;
	
	@FindBy(xpath = "(//div[@class='user-icon-container'])[2]")
	private WebElement User_iconButton;
	
	@FindBy(className = "material-icons")
	private WebElement CreateCampaignButton;
	
	
	public WebElement getCreateCampaignButton() {
		return CreateCampaignButton;
	}
	 
	@FindBy(className = "material-icons")
	private WebElement PDbutton;

	public WebElement getPDButton() {
		ProductsButton.click();
		return PDbutton;
	}

	public WebElement getQuotesButton() {
		return QuotesButton;
	}

	public WebElement getPurchaseButton() {
		return PurchaseButton;
	}

	public WebElement getSalesButton() {
		return SalesButton;
	}

	public WebElement getInvoiceButton() {
		return InvoiceButton;
	}

	@FindBy(linkText = "Invoice")
	private WebElement InvoiceButton;

	public WebElement getCampaignbutton() {
		return campaignbutton;
	}
	
	public WebElement getContactsbutton() {
		return Contactsbutton;
	}

	public WebElement getLeadButton() {
		return LeadButton;
	}

	public WebElement getOpportunities() {
		return Opportunities;
	}
	
	
	@FindBy(xpath = "//div[text()='Create User']")
	WebElement createUser;
	
	@FindBy(xpath = "//div[text()='View Users']")
	WebElement ViewUser;

	
	public void CreateUser(WebDriver driver) throws InterruptedException {
		Thread.sleep(2000);

		mouseMoveonElement(driver,Admin_consoleButton);
		createUser.click();
	}
	
	public void ViewUser(WebDriver driver) throws InterruptedException {
		Thread.sleep(2000);

		mouseMoveonElement(driver,Admin_consoleButton);
		ViewUser.click();
	}
	
	@FindBy(xpath = "//*[name()='svg' and @data-icon='right-from-bracket']")
	WebElement logout;
	
	
	public void Logout(WebDriver driver) throws InterruptedException {
	    Thread.sleep(2000);
	    mouseMoveonElement(driver,User_iconButton);

		logout.click();
	
	}
	
}
