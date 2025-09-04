package practiceDDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Multiple_data_withcondition {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Desktop\\excel\\testScriptdata2.xlsx");
		Workbook filee=WorkbookFactory.create(fis);
		Sheet sh=filee.getSheet("org");
		int n=sh.getLastRowNum();
		for(int i=0;i<n;i++){
			Row rw=sh.getRow(i);
			int m=rw.getLastCellNum();
			for(int j=0;j<m;j++) {
				Cell c1=rw.getCell(j);
				String cl=rw.getCell(j).toString();
				if(cl.equals("TC_03")) {
					System.out.println(cl);
					System.out.println(cl+"\t"+rw.getCell(j+1).toString()+"   \t"+rw.getCell(j+2).toString()+"\t"+rw.getCell(j+3).toString());
				}
				
			}
		}
		filee.close();
	}

}
