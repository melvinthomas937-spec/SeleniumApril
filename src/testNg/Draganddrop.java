package testNg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");

}@Test(priority=1)
	public void test1() throws InterruptedException
	{
	Thread.sleep(2000);
		WebElement source1= driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement trash1= driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		Actions ac=new Actions(driver);
		WebElement source2= driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement trash2= driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
	
		ac.dragAndDrop(source1, trash1).perform();
		ac.dragAndDrop(source2, trash2).perform();
		WebElement credit1=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement tcredit1=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		ac.dragAndDrop(credit1, tcredit1).perform();
		WebElement credit2=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement tcredit2=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		ac.dragAndDrop(credit2, tcredit2).perform();
			

}
@Test(priority=2)
public void test2() {
	WebElement button=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
	String s=button.getText();
	if(s.contains("Perfect!")) {
		System.out.println("pass");
	}else {
		System.out.println("fail");
	}
}
	
	
	
	
}