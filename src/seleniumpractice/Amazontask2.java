package seleniumpractice;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazontask2 {
ChromeDriver driver;
@BeforeEach
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
}
@Test
public void task() throws InterruptedException {
	Thread.sleep(2000);
	
	WebElement search=driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
	search.sendKeys("laptop",Keys.ENTER);
	
	WebElement dealsofday=driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[5]/div/a"));
	dealsofday.click();
	driver.navigate().back();
	String url="";
	
	List<WebElement>allurl=driver.findElements(By.tagName("a"));
	System.out.println("total number of urls is: "+allurl.size());
}
}
