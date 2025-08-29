package day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		//name
		//driver.findElement(By.name("q")).sendKeys("Mac");
		//id
//		 boolean currencyEnabled = driver.findElement(By.id("customerCurrency")).isEnabled();
//	
//		 System.out.println(currencyEnabled);
		
		
		//linkText and partialLinkText
		//driver.findElement(By.linkText("Register")).click();
		//driver.findElement(By.partialLinkText("Reg")).click();
		
		//classname
//		List<WebElement> links =driver.findElements(By.className("sublist-toggle"));
//		System.out.println("Total no. of links: " + links.size());
		
		//tagname
//		List<WebElement> links1 = driver.findElements(By.tagName("a"));
//		System.out.println(links1.size());
		
		List<WebElement> links2 = driver.findElements(By.tagName("img"));
		System.out.println(links2.size());
	
	
	}
}






























