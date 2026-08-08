package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionkerala {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
	

}
	@Test
	public void titleVerification() 
	{
		String actualtitle=driver.getTitle();
		String exptitle="keralaproperty";
		Assert.assertEquals(actualtitle, exptitle, "title verification mismatch");
		System.out.println("hello");
	}

	@Test
	public void ubuttonenable() 
	{
		boolean buttonenable=driver.findElement(By.id("salesearch")).isEnabled();
		Assert.assertTrue(buttonenable,"button is enable");
	}

}
