package testNg;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Greenmarknat {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.greenmarknatural.com/");
		driver.manage().window().maximize();
		
}
@Test
public void test() 
{   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement search=driver.findElement(By.xpath("//*[@id=\"srchtxtsticky\"]"));
	search.sendKeys("shampoo",Keys.ENTER);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"productdiv\"]/div[1]/a/div/div[2]/div/div/img"))).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"add-btns-section\"]/div[1]/div/div/div[1]/button/div"))).click();
	
    WebElement gotocart=driver.findElement(By.xpath("//*[@id=\"add-btns-section\"]/div[1]/div/div/div[1]/button/span/span[2]"));
    wait.until(ExpectedConditions.textToBePresentInElement(gotocart, "GO TO CART"));
    String actualText = gotocart.getText();
	
    Assert.assertEquals(actualText, "GO TO CART");
    System.out.println("Button text verified successfully.");
    
    boolean buttonenable=driver.findElement(By.xpath("//*[@id=\"vcrtid\"]/div[1]")).isEnabled();
	Assert.assertTrue(buttonenable,"button is not enabled");//soft.assertAll();
    
	driver.findElement(By.xpath("//*[@id=\"vcrtid\"]/div[1]")).click();
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@id,'btn')]"))).click();
	driver.findElement(By.xpath("//*[@value='3']")).click();
	
	
	driver.findElement(By.xpath("//*[@id=\"contiueBtnText\"]")).click();
	
	List<WebElement> menus = driver.findElements(By.xpath("//div[@id='menuList']"));
	for (WebElement menu : menus) {
	    System.out.println(menu.getText());
	}
	
	List<WebElement>allurl=driver.findElements(By.tagName("a"));
	System.out.println("total link count is "+allurl.size());
	
	
}
}
