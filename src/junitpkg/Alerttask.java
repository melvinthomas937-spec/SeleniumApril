package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerttask {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
}
	@Test
	public void simpleAlert() 
	{

		WebElement simpleale=driver.findElement(By.xpath("//*[@onclick=\"alertbox()\"]"));
		simpleale.click();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		a.accept();
		System.out.println("alert text ="+alerttext);
		
		WebElement promptalecl=driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/ul[1]/li[2]/a[1]"));
		promptalecl.click();
		
		WebElement promptale=driver.findElement(By.xpath("//*[@onclick=\"confirmbox()\"]"));
		promptale.click();
		Alert b=driver.switchTo().alert();
		String prompttext=b.getText();
		b.dismiss();
		System.out.println("alert text ="+prompttext);
     	WebElement confirmationale=driver.findElement(By.xpath("//a[normalize-space()='Alert with Textbox']"));
        confirmationale.click();
        WebElement promptbox=driver.findElement(By.xpath("//button[normalize-space()='click the button to demonstrate the prompt box']"));
        promptbox.click();
		Alert c=driver.switchTo().alert();
		String confirmationtext=c.getText();
		c.sendKeys("jimmy");
		System.out.println("alert text ="+confirmationtext);
		c.dismiss();
		
		
	}

}
