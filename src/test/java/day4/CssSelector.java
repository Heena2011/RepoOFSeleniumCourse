package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();//maximize the browser window
		
		// tag id   tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirts");
		
		//tag class		tag.classname
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-Shirts");
		
		//tag attribute           tag[attribute="value"]
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-Shirts");
		
		//tag class attribute    tag.classname[attribute="value"]
		
		//driver.findElement(By.cssSelector("input.search-box-text[placeholder=\"Search store\"]")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector(".search-box-text[placeholder=\"Search store\"]")).sendKeys("T-Shirts");
		
		
	}
}
