package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertboxtask {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/elbin/Desktop/melvin%20testing/alert.html");
		
}
@Test
public void Alertpage() 
{
	
	
	WebElement alertclick=driver.findElement(By.xpath("//input[@value='Display alert box']"));
	alertclick.click();
	Alert a=driver.switchTo().alert();
	String alerttext=a.getText();
	a.accept();
	System.out.println("alert text ="+alerttext);
	
	WebElement firstname=driver.findElement(By.xpath("//*[@name=\"firstname\"]"));
	firstname.sendKeys("John");
	WebElement lastname=driver.findElement(By.xpath("//*[@name=\"lastname\"]"));
	lastname.sendKeys("David");
	
}

}
