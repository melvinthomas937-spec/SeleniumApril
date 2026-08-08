package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Buttonverify {
	ChromeDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlloading()
	{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test() {
		WebElement button=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[2]/form[1]/div[1]/div[4]/input[1]"));
		String s=button.getAttribute("value");
		if(s.contains("Check availability")) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
	}

}
