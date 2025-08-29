package day42;

/*
 * openapp
 * login
 * logout*/
import org.testng.annotations.Test;

public class FirstTestCase {
  
	@Test(priority = -100)
	public void openapp() {
		System.out.println("App is opening");
	}
	@Test(priority = 1)
	public void login() {
		System.out.println("log in to app");
	}
	@Test(priority = 3)
	public void logout() {
		System.out.println("log out from app");
	}
}
