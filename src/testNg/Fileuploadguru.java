package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Fileuploadguru {
	ChromeDriver driver;
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlloading()
	{
		driver.get("https://demo.guru99.com/test/upload/");
	}
	@Test
	public void test1() {
		WebElement fileup=driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		fileup.sendKeys("C:\\Users\\elbin\\Desktop\\SELENIUM PRACTICE FILE\\tesfileupload.docx");
		driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
		driver.findElement(By.id("submitbutton")).click();
		
	}

}
