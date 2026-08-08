package junitpkg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AmazonTask {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	 @Test
	   public void testing() throws InterruptedException {
		 Thread.sleep(2000);
		 WebElement search=driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		 search.sendKeys("Books",Keys.ENTER);

		 WebElement bestsell=driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[4]/div/a"));
		 bestsell.click();
		 WebElement hello=driver.findElement(By.xpath("//*[@id='nav-tools']/div[2]/a"));
		 hello.click();
		 WebElement login=driver.findElement(By.xpath("//input[@id=\"ap_email_login\"]"));
		 login.sendKeys("testingbymel");
		 WebElement continuebutton=driver.findElement(By.xpath("//span[@id='continue']/span/input"));
		 continuebutton.click();
		 driver.navigate().back();
		 driver.navigate().back();
		 WebElement cart=driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
		 cart.click();
		 WebElement hamburger=driver.findElement(By.xpath("//a[@id=\"nav-hamburger-menu\"]"));
		 hamburger.click();
	 }
}
