package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Keralapropertylog {
	ChromeDriver driver;
	@BeforeClass
	
		public void setUp() {
			driver=new ChromeDriver();
		}
	
	@BeforeMethod
	public void urlloading(){
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Parameters({"user","pass"})
	@Test
	public void user(String user,String pass ) {
		WebElement login=driver.findElement(By.id("ulogin"));
		login.sendKeys(user);
		WebElement password=driver.findElement(By.name("upass"));
		password.sendKeys(pass);
		driver.findElement(By.id("sub_logbtn")).click();
		
		
	}

}
