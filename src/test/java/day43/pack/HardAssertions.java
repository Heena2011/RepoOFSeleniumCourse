package day43.pack;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;
import org.testng.Assert;
public class HardAssertions {
  @Test
  public void test() {
	  
	  //assertEquals("xyz", "xyz");//pass
	  //assertEquals(123, 345);//fail
	  
	  //assertEquals("abc", 123);
	 // assertEquals("123", 123);
	  
	  //assertNotEquals(123, 123);//false
	  //assertNotEquals(123, 234);
	 // assertTrue(true);//true
	 // assertTrue(false);//false
	  
	 // assertFalse(1==2);//true
	  //assertFalse(1==1);//falsed
	  
	  Assert.fail();//if we want to fail the test case we can use this method
}
}
