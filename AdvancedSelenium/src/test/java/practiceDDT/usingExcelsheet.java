package practiceDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class usingExcelsheet {
	public static void main(String[] args) throws EncryptedDocumentException, IOException{
		// step 1 :- get the Excel path location and java object of the physical Excelfile
		   FileInputStream fis=new FileInputStream("C:\\Users\\Dell\\Desktop\\excel\\testScriptdata.xlsx"); 
		
		// step 2 :- open the workBook in read mode
		  Workbook wb =  WorkbookFactory.create(fis);
		   
		// step 3 :- get the control of the "org" sheet
		   	Sheet sh=wb.getSheet("org");
		   	
		// step 4 :- get the control of the "1st" row
		   	Row rw=sh.getRow(1);
		   	
		// step 5 :- get the control of the "2nd" cell and read the data from the cell
		   	Cell cc=rw.getCell(2);
		   	
		// step 6 :- get the value which is present the in the cell
		   	String data=cc.getStringCellValue();
		   	System.out.println(data);
		
	}

}
 