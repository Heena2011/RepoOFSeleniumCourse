package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//single file upload-Test1.txt
		/*driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("F:\\SeleniumCourseWorkSpace\\seleniumwebdriver\\Test1.txt");
		if((driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li"))).getText().equals("Test1.txt")) {
			System.out.println("File uploaded successfully");
		}else {
			System.out.println("not uploaded");
		}*/
		
		//Multiple files uploaded
		String file1 = "F:\\SeleniumCourseWorkSpace\\seleniumwebdriver\\Test1.txt";
		String file2 = "F:\\SeleniumCourseWorkSpace\\seleniumwebdriver\\Test2.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		int noOfFilesUploaded = driver.findElements(By.xpath("//ul[@id=\"fileList\"]//li")).size();
		
		//Validate file numbers
		if(noOfFilesUploaded==2) {
			System.out.println("All files are uploaded");
		}else {
			System.out.println("Files are not uploaded or incorrect files uploaded");
		}
		// validate file names
		if(driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li[1]")).getText().equals("Test1")
				&& driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li[2]")).getText().equals("Test2")) {
			System.out.println("Files names matching");
		}else {
			System.out.println("Files are not matching");
		}
	}
}
