package day43.pack;

import org.testng.annotations.*;

public class C1 {
  @Test
  public void abc() {
  System.out.println("this is abc from c1..");
  }
  
  @BeforeTest
  void bt() {
	  System.out.println("Thid is before test method");
  }
}
