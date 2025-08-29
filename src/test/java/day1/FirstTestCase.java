package day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*
 * Test case
 * 1) Launch browser(chrome)
 * 2) Open URL https://demo.opencart.com/
 * 3)Validate title should be "Your Store" 
 * 4) Close browser*/
public class FirstTestCase {

	public static void main(String[] args) {
		//1)Launch browser (chrome)
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver1 = new ChromeDriver();
		//2) Open URL https://demo.opencart.com/
		 driver1.get("https://demo.opencart.com/");
		//3)Validate title should be "Your Store"
		 String act_title = driver1.getTitle();
		 if(act_title.equals("Your Store")) {
			 System.out.println("Test Passed");
		 }else {
			 System.out.println("Test Failed");
		 }
		 // 4) Close browser
		 //driver1.close();
		 driver1.quit();
		 
	}
}
