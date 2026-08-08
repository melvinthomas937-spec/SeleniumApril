package testNg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightClickGuru {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
	}@Test
	public void test()
	{
		WebElement rclick= driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		WebElement dbclick= driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		Actions ac=new Actions(driver);
		ac.contextClick(rclick).perform();
		WebElement alert =driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
		alert.click();
		Alert a=driver.switchTo().alert();
		a.accept();
	    ac.doubleClick(dbclick).perform();
		Alert b=driver.switchTo().alert();
		b.accept();
		
}
}