package day42;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/*
 * Open Application
 * Test Logo Presence
 * Login
 * Close*/
import org.testng.annotations.Test;

import com.google.common.annotations.VisibleForTesting;

public class OrangeHRMTest {
  
	WebDriver driver;
	@Test(priority = 1)
	public void openapp() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	@Test(priority = 2)
	public void testLogo() throws Exception {
		Thread.sleep(3000);
	Boolean logo=	driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		System.out.println(logo);
	}
	@Test(priority = 3)
	public void TestLogin() {
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
	@Test(priority = 4)
	public void TestLogout() {
		driver.quit();
	}
}
