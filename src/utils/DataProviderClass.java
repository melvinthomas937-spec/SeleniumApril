package utils;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderClass {
	
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	
}
	@DataProvider(name="loginData")
	public Object[][] getData() throws Exception{
		String path="C:\\Users\\elbin\\Desktop\\SELENIUM PRACTICE FILE\\excel\\Book1.xlsx";
		return Excelutils.getTestData(path, "sheet1");
	}
	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {
		driver.findElement(By.id("ulogin")).clear();
		driver.findElement(By.id("ulogin")).sendKeys(username);
		driver.findElement(By.id("upass")).clear();
		driver.findElement(By.id("upass")).sendKeys(password);
		driver.findElement(By.id("sub_logbtn")).click();
		System.out.println("executed for: "+username);
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.urlContains("myhome"));
	}
}