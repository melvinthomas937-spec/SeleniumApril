package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Books {
	
	ChromeDriver driver;
	@BeforeEach
	 public void setUp() {
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com");
	}
	@Test
	public void search() {
		WebElement search= driver.findElement(By.name("q"));
		search.sendKeys("books",Keys.ENTER);
		//driver.findElement(By.name("btnK")).click();
	}

}
