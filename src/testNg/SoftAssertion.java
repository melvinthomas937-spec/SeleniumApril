package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;//*[@id=\"gh-search-btn\"]
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
}

	@Test
	public void test() 
	
	{   
		SoftAssert soft=new SoftAssert();
	    String buttontext=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]")).getText();
		String exptext="Search1";
		soft.assertEquals(buttontext, exptext,"text mismatch");
		
		boolean button=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]")).isEnabled();
		soft.assertTrue(button,"button is not enabled");
		System.out.println("button is enabled");
		soft.assertAll();
	}
}
