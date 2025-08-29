package day43.pack;


import org.testng.annotations.*;

public class C2 {
	@Test
	  public void xyz() {
	  System.out.println("this is xyz from c2..");
	  }
	  
	  @AfterTest
	  void bt() {
		  System.out.println("Thid is after test method");
	  }
}
