
package Practicefiles;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class practice {
	
	@Test
	public void assertionstest() {
		System.out.println("Step-1");
		System.out.println("Step-2");
		Assert.assertTrue(true);
		System.out.println("Step-3");
		Assert.assertTrue(false);

		System.out.println("Step-4");
	}
	@Test
	public void assertionstest2() {
		//Assertion nw=new Assertion();\
		System.out.println("----------------------------");

		SoftAssert nw=new SoftAssert();
		System.out.println("Step-1");
		nw.assertTrue(false);
		System.out.println("Step-2");
		System.out.println("Step-3");
		nw.assertTrue(true);
		System.out.println("Step-4");
		nw.assertAll();
	}
	

}
