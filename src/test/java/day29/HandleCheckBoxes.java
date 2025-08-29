package day29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Select specific elements
		driver.findElement(By.xpath("//input[@id='sunday']")).click();
		//select all the checkboxes
		List<WebElement> elements = driver.findElements(By.xpath("//input[@class='form-check-input' and  @type='checkbox']"));
		
		for(WebElement ele: elements) {
			ele.click();
		}
		
		Thread.sleep(3000);
		//unselect the first 2 check boxes
		for(int i=0; i<2; i++) {
			
			if(elements.get(i).isSelected()) {
			elements.get(i).click();
			}
		}
		
		//select last 3 checkboxes
		//total no. of checkboxes-how many checkboxes want to select = starting index
		//7-3=4 (starting index) 
		
//		for(int i=4; i<elements.size();i++) {
//			elements.get(i).click();
//		}
		
	
		
	}
}
