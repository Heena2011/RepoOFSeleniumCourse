package day43.pack;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class AssertionDemo {
	@Test
	public void testTitle() {
		String title1 = "Opencart";
		String title2 = "Opencart";

		// System.out.println(title1.equals(title2));
//  if(title1.equals(title2)) {
//	  System.out.println("Test passed");
//  }else {
//	  System.out.println("Test Failed");
//  }

		//assertEquals(title1, title2);
		if (title1.equals(title2)) {
			System.out.println("Test passed");
			assertTrue(true);
		} else {
			System.out.println("Test Failed");
			assertTrue(false);
		}
	}
}
