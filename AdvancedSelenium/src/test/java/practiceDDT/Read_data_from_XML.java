package practiceDDT;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class Read_data_from_XML {

	@Test
	public void sampleTest(XmlTest test) {
		System.out.println("execute Sample test case");
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
		
	}
	
}



