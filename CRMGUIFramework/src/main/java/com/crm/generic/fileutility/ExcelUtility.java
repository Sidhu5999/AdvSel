package com.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDatafromExcel(String SheetName,int rowNum, int CelNum) throws EncryptedDocumentException, IOException {
		FileInputStream Excel=new FileInputStream("./resourcesoftestdata/testScriptdata2.xlsx");
		Workbook wb=WorkbookFactory.create(Excel);
		String data=wb.getSheet(SheetName).getRow(rowNum).getCell(CelNum).toString();	
		wb.close();
		return data;	
	}
	
	public int getRowCount(String SheetName) throws Throwable {
		FileInputStream Excel=new FileInputStream("./resourcesoftestdata/testScriptdata2.xlsx");
		Workbook wb=WorkbookFactory.create(Excel);
		int rowcount=wb.getSheet(SheetName).getLastRowNum();
		wb.close();
		return rowcount;	
	}
	
	public void setDataintoExcel(String SheetName,int row,int cell, String data) throws Throwable {
		FileInputStream Excel=new FileInputStream("./resourcesoftestdata/");
		Workbook wb=WorkbookFactory.create(Excel);
		wb.getSheet(SheetName).getRow(row).createCell(cell).setCellValue(data);
		
		FileOutputStream fos=new FileOutputStream("./resourcesoftestdata/");
		wb.write(fos);
		wb.close();
	} 
	
}
