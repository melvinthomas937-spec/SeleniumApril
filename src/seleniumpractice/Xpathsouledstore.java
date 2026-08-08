package seleniumpractice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathsouledstore {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.thesouledstore.com/login/");
	}
   @Test
   public void logIn() {
	   WebElement phonenumber=driver.findElement(By.xpath("//input[@type='text']"));
	   phonenumber.sendKeys("423373338",Keys.ENTER);
   }
}
