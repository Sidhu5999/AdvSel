package com.crm.CreateProductPckg;
import org.testng.annotations.Test;

import com.comcast.crm.Objectrepositoryutility.HomePage;
import com.comcast.crm.Objectrepositoryutility.ProductPage;
import com.crm.baseTest.BaseClass;
import com.crm.generic.WebdriverUtility.JavaUtility;
import com.crm.generic.WebdriverUtility.WebDriverutility;
import com.crm.generic.fileutility.ExcelUtility;

public class CreateProduct extends BaseClass {
		@Test(groups="regression")
      public void CreateProductTest() throws Throwable {
    	  JavaUtility jav=new JavaUtility();
    	  int rn = jav.getRandonNumber();
    	  
    	  WebDriverutility wu=new WebDriverutility();
    	  wu.waitforPageToLoad(driver);
    	  
    	  ExcelUtility file=new ExcelUtility();
    	  String Productname=file.getDatafromExcel("Product_Details", 1, 0)+rn;
    	  String Cateogry=file.getDatafromExcel("Product_Details", 1, 1);
    	  String Quantity=file.getDatafromExcel("Product_Details", 1, 2);
    	  String Price=file.getDatafromExcel("Product_Details", 1, 3);
    	  String Vendor=file.getDatafromExcel("Product_Details", 1, 4);
    	  
    	  HomePage hp=new HomePage(driver);
    	  hp.getPDButton().click();
    	  
    	  ProductPage pg=new ProductPage(driver);
    	  pg.createProduct(Productname, Quantity, Price, Cateogry, Vendor);
    	  
      }
}
