package com.crm.Createorg;

import org.testng.annotations.Test;

import com.comcast.crm.Objectrepositoryutility.CreateCampaignPage;
import com.comcast.crm.Objectrepositoryutility.DeleteCampaignPage;
import com.comcast.crm.Objectrepositoryutility.HomePage;
import com.crm.baseTest.BaseClass;
import com.crm.generic.WebdriverUtility.JavaUtility;
import com.crm.generic.fileutility.ExcelUtility;

public class CreateCampaign extends BaseClass {

	@Test(groups="smoke")
	public void CreateCampaignTest() throws Throwable {		

		JavaUtility ju=new JavaUtility();
		int rn=ju.getRandonNumber();
		String ExpectedDate=ju.getRequiredDateYYYYMMDD(5);
		
		ExcelUtility Elib=new ExcelUtility();
		String Campaignname=Elib.getDatafromExcel("org", 1, 2)+rn;
		String Targetsize=Elib.getDatafromExcel("org", 1, 3);
	
		HomePage hp=new HomePage(driver);
		hp.getCreateCampaignButton().click();
		
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
	    System.out.println(ccp.createCampaignwithMandatory(Campaignname, Targetsize));
	    
		hp.getCreateCampaignButton().click();
		
		System.out.println(ccp.createCampaignwithClosedate(Campaignname, Targetsize, ExpectedDate));
		
		DeleteCampaignPage dp=new DeleteCampaignPage(driver);
		System.out.println(dp.createCampaignwithMandatory(Campaignname, Targetsize));
		System.out.println(dp.DeletCampaign(Campaignname, driver));
			

	}

}
