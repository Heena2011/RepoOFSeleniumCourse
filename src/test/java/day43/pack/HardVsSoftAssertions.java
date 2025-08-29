package day43.pack;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.*;

import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
 // @Test
//  public void test_hardassertions() {
//	  System.out.println("testng");
//	  System.out.println("testng");
//	  assertEquals(123, 234);//hard assertions
//	  System.out.println("testng");
//	  System.out.println("testng");
//	  
//  }
	SoftAssert sa = new SoftAssert();
	@Test
  public void test_softassertions() {
	  System.out.println("testng");
	  System.out.println("testng");
//	 
	  sa.assertEquals(123, 234);
	
	  System.out.println("testng");
	  System.out.println("testng");
	  sa.assertAll();
	   
  }
}
