package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaxpath {
	 ChromeDriver driver;
	 @BeforeEach
	 public void setUp() {
		 driver=new ChromeDriver();
		 driver.get("https://keralaproperty.in/member/login/");
	 }
	 @Test
	 public void logIn() {
		driver.findElement(By.xpath("//input[@id='ulogin']")).sendKeys("jimmy@gmail.com");
		
		driver.findElement(By.xpath("//input[@name=\"upass\"]")).sendKeys("123456123");
		driver.findElement(By.xpath("//input[@type=\"button\"]")).click();
		
		
		
		}
		
		

}
