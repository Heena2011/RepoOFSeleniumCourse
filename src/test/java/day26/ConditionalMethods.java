package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		boolean isDispalyed = driver.findElement(By.xpath("//h1[normalize-space()='Automation Testing Practice']")).isDisplayed();
		System.out.println("Title is Displayed " + isDispalyed);
		
		boolean isGender = driver.findElement(By.xpath("//input[@id='male']")).isEnabled();
		System.out.println("Male gender is enabled: " + isGender);
		

		boolean isFeGender = driver.findElement(By.xpath("//input[@id='female']")).isEnabled();
		System.out.println("Female gender is enabled: " + isFeGender);
		
		 boolean isSelected = driver.findElement(By.xpath("//input[@id='sunday']")).isSelected();
		 System.out.println(isSelected);
		 
	}
}
