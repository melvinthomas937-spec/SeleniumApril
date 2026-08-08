package testNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Keralaformfill {
WebDriver driver;
	
	@BeforeTest
	public void beforetest() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
}
	@Test
	public void test() throws InterruptedException {
		Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));

		WebElement user= driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
		user.sendKeys("checkforbugs5678@gmail.com");
		WebElement pass= driver.findElement(By.xpath("//*[@id=\"upass\"]"));
		pass.sendKeys("bugofbug@777");
		WebElement button= driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]"));
		button.click();
		Thread.sleep(2000);
		
		WebElement addproperty= driver.findElement(By.xpath("//a[normalize-space()='Add Property']"));
		addproperty.click();
		
		WebElement propertyfor=driver.findElement(By.xpath("//*[@id=\"proptype\"]"));
		Select value= new Select(propertyfor);
		value.selectByVisibleText("For Sale");
		
	}

}
