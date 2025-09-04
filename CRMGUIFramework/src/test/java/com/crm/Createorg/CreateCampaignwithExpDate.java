package com.crm.Createorg;

import org.testng.annotations.Test;

import com.comcast.crm.Objectrepositoryutility.CreateCampaignPage;
import com.comcast.crm.Objectrepositoryutility.HomePage;
import com.crm.baseTest.BaseClass;
import com.crm.generic.WebdriverUtility.JavaUtility;
import com.crm.generic.fileutility.ExcelUtility;

public class CreateCampaignwithExpDate extends BaseClass{
	
	@Test (groups="smoke")
	public void CreateCampaignwithExpDateTest() throws Throwable {		

		JavaUtility ju=new JavaUtility();
		int rn=ju.getRandonNumber();
		String ExpectedDate=ju.getRequiredDateYYYYMMDD(5);
		
		ExcelUtility Elib=new ExcelUtility();
		String Campaignname=Elib.getDatafromExcel("org", 1, 2)+rn;
		String Targetsize=Elib.getDatafromExcel("org", 1, 3);
	
		HomePage hp=new HomePage(driver);
		hp.getCreateCampaignButton().click();
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.createCampaignwithClosedate(Campaignname, Targetsize, ExpectedDate);
	}

}
