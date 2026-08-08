package seleniumpractice;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaXpathprac {
	
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void logIn() {
		WebElement user=driver.findElement(By.xpath("//input[@id='ulogin']"));
		user.sendKeys("don@gmail.com");
		WebElement password=driver.findElement(By.xpath("//input[@name=\"upass\"]"));
		password.sendKeys("123445678");
		driver.findElement(By.xpath("//input[@type=\"button\"]")).click();
		
	}
	 }
