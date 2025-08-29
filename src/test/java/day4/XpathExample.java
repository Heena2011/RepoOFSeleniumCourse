package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().window().maximize();
		//Xpath with single attribute
		//driver.findElement(By.xpath("//input[@id=\"small-searchterms\"]")).sendKeys("T-shirts");
	
		//Xpath with multiple attribute
		
		//driver.findElement(By.xpath("//input[@name='q'][@placeholder='Search store']")).sendKeys("T-Shirts");
		
		//Xpath with 'and' 'or' operators
		//driver.findElement(By.xpath("//input[@name='q'and @placeholder='Search store']")).sendKeys("T-Shirts");
		//driver.findElement(By.xpath("//input[@name='q'or @placeholder='search store']")).sendKeys("T-Shirts");
		
		//xpath with text() - inner text
		
		//driver.findElement(By.xpath("//*[text()='Apple MacBook Pro']")).click();
		//boolean isTextDispalyed = driver.findElement(By.xpath("//h2[text()='Welcome to our store']")).isDisplayed();
		//System.out.println("text is displayed : " + isTextDispalyed);
	
		//String text = driver.findElement(By.xpath("//h2[text()='Welcome to our store']")).getText();
		//System.out.println("Test is: " + text);
		
		
		//xpath with contains()
		
		//driver.findElement(By.xpath("//input[contains(@id,'sma')]")).sendKeys("T-Shirts");
		
		//xpath with starts-with()
		
		//driver.findElement(By.xpath("//input[starts-with(@id,'sma')]")).sendKeys("T-Shirts");
	
		//chained xpath
		boolean islogo = driver.findElement(By.xpath("//div[@class='header-logo']/a/img")).isDisplayed();
		System.out.println("Logo is dispalyed: " + islogo);
	
	
	
	
	}
}
