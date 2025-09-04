package practiceDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Multiple_row_data {
	public static void main(String[] args) throws IOException {
			FileInputStream filee=new FileInputStream("C:\\Users\\DELL\\Desktop\\excel\\testScriptdata.xlsx");
			Workbook wb=WorkbookFactory.create(filee);
			Sheet sh=wb.getSheet("Details_mobiles");	
			int rowCount = sh.getLastRowNum();
			for(int i=0;i<=rowCount; i++) {
				Row rw=sh.getRow(i);
				String clum1 = sh.getRow(i).getCell(0).getStringCellValue();
				String clum2 = sh.getRow(i).getCell(1).getStringCellValue();
				System.out.println(clum1 +"\t"+"\t"+ clum2);
			}
			wb.close();
		}
}
 