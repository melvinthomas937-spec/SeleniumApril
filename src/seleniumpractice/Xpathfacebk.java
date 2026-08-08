package seleniumpractice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathfacebk {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void logIn() {
		WebElement user=driver.findElement(By.xpath("//input[@type='text']"));
		user.sendKeys("donjohn@gmail.com");
		WebElement pass=driver.findElement(By.xpath("//input[@type='password']"));
		pass.sendKeys("55768779",Keys.ENTER);
	
		
	}

}
