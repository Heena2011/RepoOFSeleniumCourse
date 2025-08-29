package day43;

import org.testng.annotations.*;

/*Login --@BeforeClass
 * Search -- @Test
 * Adv Search --@Test
 * Logout--AfterClass*/
public class AnnotationsDemo2 {
 
	@BeforeClass
	void login() {
		System.out.println("this is login");
	}
	
	@Test(priority = 1)
	void search() {
		System.out.println("this is search");
	}
	
	@Test(priority = 2)
	void advSearch() {
		System.out.println("this is adv search");
	}
	@AfterClass
	void logout() {
		System.out.println("this is logout");
	}
	
}
