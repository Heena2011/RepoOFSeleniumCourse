package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		String title=driver.getTitle();
		System.out.println("Title of webpage is: " + title);
		
		String getCurrentUrl = driver.getCurrentUrl();
		System.out.println("Current url of website is: " + getCurrentUrl);
		
		//System.out.println(driver.getPageSource());
		
//		String windowId = driver.getWindowHandle();
//		System.out.println(windowId);
		
		driver.findElement(By.xpath("//a[normalize-space()='Blog']")).click();
		
		Set<String> windowIds = driver.getWindowHandles();
		
		System.out.println(windowIds);
		
	}
}
