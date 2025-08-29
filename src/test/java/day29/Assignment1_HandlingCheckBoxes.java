package day29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1_HandlingCheckBoxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		//select specific check box
	WebElement firstcheckBox =	driver.findElement(By.xpath("//table[@id='productTable']//input[@type='checkbox']"));
	firstcheckBox.click();
	
	//select all checkboxes
	List<WebElement> checkboxes =driver.findElements(By.xpath("//table[@id='productTable']//input[@type='checkbox']"));
	for(WebElement checkbox: checkboxes) {
		checkbox.click();
	}
	}
	
	

}
