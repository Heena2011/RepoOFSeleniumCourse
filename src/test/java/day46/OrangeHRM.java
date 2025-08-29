package day46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(day46.MyListener.class)
public class OrangeHRM {
	WebDriver driver;

	@BeforeClass
	public void openapp() throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

	@Test(priority = 1)//pass
	public void testLogo() {

		Boolean logo = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
//		System.out.println(logo);
		Assert.assertEquals(logo, true);

	}

	@Test(priority = 2)//fail
	public void TestAppURL() {

		Assert.assertEquals(driver.getCurrentUrl(),
				"https://opensource-dem.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority = 3, dependsOnMethods = "TestAppURL")//skip
	void tetsHomePageTitle() {
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}

	@AfterClass//pass
	public void TestLogout() {
		driver.quit();

	}
}
