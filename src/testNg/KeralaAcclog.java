package testNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//https://keralaproperty.in/member/myhome/

public class KeralaAcclog {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	

}
	@Test
	public void test()
	{   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));

		WebElement user= driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
		user.sendKeys("checkforbugs5678@gmail.com");
		WebElement pass= driver.findElement(By.xpath("//*[@id=\"upass\"]"));
		pass.sendKeys("bugofbug@777");
		WebElement button= driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]"));
		button.click();
		String expurl="https://keralaproperty.in/member/myhome/";
		wait.until(ExpectedConditions.urlToBe(expurl));
	
       
		//*[@id="sub_logbtn"]
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();



	}

}