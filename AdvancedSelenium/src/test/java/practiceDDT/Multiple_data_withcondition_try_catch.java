package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Multiple_data_withcondition_try_catch {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Desktop\\excel\\testScriptdata2.xlsx");
		Workbook filee=WorkbookFactory.create(fis);
		Sheet sh=filee.getSheet("org");
		int n=sh.getLastRowNum();

	}

}
