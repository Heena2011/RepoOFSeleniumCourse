package day44;

import static org.testng.Assert.*;

import org.testng.annotations.Test;

public class DependencyMethods {
 
	@Test(priority = 1)
	void openapp() {
		assertTrue(false);
	}
	
	@Test(priority = 2, dependsOnMethods = {"openapp"})
	void login() {
		assertTrue(true);
	}
	
	@Test(priority = 3,dependsOnMethods = {"login"})
	void search() {
		assertTrue(true);
	}
	@Test(priority = 4,dependsOnMethods = {"login"})
	void advsearch() {
		assertTrue(true);
	}
	@Test(priority = 5,dependsOnMethods = {"login"})
	void logout() {
		assertTrue(true);
	}
}
