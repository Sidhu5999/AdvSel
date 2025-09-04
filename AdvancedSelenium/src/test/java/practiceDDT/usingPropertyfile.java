package practiceDDT;

import java.io.FileInputStream;
//import java.io.FileNotFoundExce
import java.util.Properties;

public class usingPropertyfile {
	public static void main(String[] args) throws Exception {

		// STEP NO:-1 -- Get the java representation object of the physical file
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\Advance Selenium\\Commondata.properties");

		// STEP NO:-2 -- Using Properties class, load all the Keys
		Properties pobj = new Properties();

		pobj.load(fis);

		// Step no:-3 -- Get the value based on the key
		System.out.println(pobj.getProperty("username"));
		System.out.println(pobj.getProperty("password"));
		System.out.println(pobj.getProperty("url"));
		System.out.println(pobj.getProperty("browser"));




	}
}
