package day47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	WebDriver driver;
	//constructor
	LoginPage2(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);//Mandatory
	}
	
	//Locators
	

//	By txt_username_loc = By.xpath("//input[@placeholder='Password']");
//	By txt_password_loc = By.xpath("//input[@placeholder='Username']");
//	By btn_login_loc =By.xpath("//div[@class='oxd-form-actions orangehrm-login-action']");
	//@FindBy(xpath="//input[@placeholder='Username']")
	@FindBy(how=How.XPATH, using="//input[@placeholder='Username']")
	WebElement txt_username_loc;
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txt_password_loc;
	@FindBy(xpath="//div[@class='oxd-form-actions orangehrm-login-action']")
	WebElement btn_login_loc;
	
	
	//Action methods
	public void setUserName(String user) {
		//driver.findElement(txt_username_loc).sendKeys(user);
		txt_username_loc.sendKeys(user);
	}
	
	public void setPassword(String pwd) {
		//driver.findElement(txt_password_loc).sendKeys(pwd);
		txt_password_loc.sendKeys(pwd);
	}
	public void clickLogin() {
		//driver.findElement(btn_login_loc);
		btn_login_loc.click();
	}
}
