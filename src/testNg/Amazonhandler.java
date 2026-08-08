package testNg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonhandler {
WebDriver driver;
	
	@BeforeTest
	public void beforetest() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
}
	@Test
	public void test() throws InterruptedException {
		Thread.sleep(2000);
	WebElement search=driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
	search.sendKeys("Lava bold N2 phone",Keys.ENTER);
//	Actions action=new Actions(driver);
//	action.scrollByAmount(0, 500).perform();
	Thread.sleep(2000);
	WebElement phone=driver.findElement(By.xpath("//h2[@aria-label='Sponsored Ad - Bold N2 (Indus Black, 4 GB RAM, 64 GB Storage) | 13MP AI Dual Rear Camera | Largest 6.75\" HD+ Display | 5000 mAh Battery & 10W Charging | IP64 Water & Dust Proof | Charger & Phone-Case in Box']//span[contains(text(),'Bold N2 (Indus Black, 4 GB RAM, 64 GB Storage) | 1')]"));
	phone.click();
	

	ArrayList<String>li=new ArrayList<>(driver.getWindowHandles());
	driver.switchTo().window(li.get(1));
	
	
	driver.manage().window().maximize();
	Actions action=new Actions(driver);
	action.scrollByAmount(0, 500).perform();
	
	WebElement addtocart=driver.findElement(By.xpath("//div[@class='a-section a-spacing-none a-padding-none']//input[@id='add-to-cart-button']"));
	addtocart.click();
	
	
	
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}