package com.comcast.crm.Objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Auto healing concept using 2 locators on same web element 
	//Any one locator can be true it works
	@FindAll({@FindBy(id="username"), @FindBy(xpath="//input[@name='username']")})
	private WebElement username;
	
	// FindBys --> 2 locators should be true 
	@FindBys({@FindBy(id="inputPassword") , @FindBy(xpath="//input[@name='password']") })
	private WebElement password;//https://marketplace.eclipse.org/content/testng-eclipse#maint-content-area
	
	@FindBy(xpath = "//button[text()='Sign In']") 
	private WebElement signin;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getSignin() {
		return signin;
	}
	
	public void loginToapp(String username, String password) {
		//this.driver.manage().window().maximize();
		getUsername().sendKeys(username);
		this.password.sendKeys(password);
		signin.click();
		
		}
	

}
