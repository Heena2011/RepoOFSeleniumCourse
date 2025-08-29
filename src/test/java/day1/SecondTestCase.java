package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Test case
 * 1) Launch browser(chrome)
 * 2) Open URL https://demo.nopcommerce.com/
 * 3)Validate title should be "nopcommerce demo Store" 
 * 4) Close browser*/
public class SecondTestCase {

	public static void main(String[] args) {
		
		//1) Launch browser(chrome)
		WebDriver driver = new ChromeDriver();
		//2) Open URL https://demo.nopcommerce.com/
		driver.get("https://demo.nopcommerce.com/");
		//3)Validate title should be "nopCommerce demo store. Home page title"
		String title = driver.getTitle();
		if(title.equals("nopCommerce demo store. Home page title")) {
			System.out.println("Test passed");
		}else {
			System.out.println("Test not passed");
		}
		
		//4) Close browser
		//driver.close();
		driver.quit();
	}
}
