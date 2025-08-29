package day43.pack;

import org.testng.annotations.*;

public class AllAnnotations {
  
	@BeforeSuite
	void bs() {
		System.out.println("Before suite");
	}
	@AfterSuite
	void as() {
		System.out.println("After suite");
	}
	@BeforeMethod
	void bm() {
		System.out.println("Before method");
	}
	@AfterMethod
	void am() {
		System.out.println("After method");
	}
	@BeforeClass
	void bc() {
		System.out.println("Before class");
	}
	@AfterClass
	void ac() {
		System.out.println("After class");
	}
	@BeforeTest
	void bt() {
		System.out.println("before test");
	}
	@AfterTest
	void at() {
		System.out.println("After test");
	}
	@Test(priority = 1)
	void TestMethod1() {
		System.out.println("This is test method1");
	}
	@Test(priority = 2)
	void TestMethod2() {
		System.out.println("This is test method2");
	}
}
