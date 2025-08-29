package day43;

import org.testng.annotations.*;
/*
 * login--@BeforeMethod
 * Search--@Test
 * Logout--@AtferMethod
 * login
 * Advanced search--@Test
 * Logout*/
public class AnnotationsDemo1 {
  
	@BeforeMethod
	void login() {
		System.out.println("This is login");
	}
	
	@Test(priority = 1)
	void search() {
		System.out.println("This is search");
	}
	
	
	@Test(priority = 2)
	void advSearch() {
		System.out.println("This is adv search");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("This is logout");
	}
	
	
}
