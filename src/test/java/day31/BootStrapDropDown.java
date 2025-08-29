package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BootStrapDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.jquery-az.com/10-demos-of-bootstrap-multiselect-dropdown-by-using-jquery/");

       
        // ✅ Click dropdown
        driver.findElement(By.xpath("//a[normalize-space()='Web']//*[name()='svg']")).click();

        // (2) Capture all options
        List<WebElement> options = driver.findElements(
                By.xpath("//ul[contains(@class,'sub-menu')]//li")
        );
        System.out.println("Number of options: " + options.size());

        // (3) Print options
        for (WebElement op : options) {
            System.out.println(op.getText());
        }

        // (4) Select multiple options
        for (WebElement op : options) {
            String text = op.getText();
            if (text.equals("Java") || text.equals("Bootstrap 3")) {
                op.click();
            }
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
