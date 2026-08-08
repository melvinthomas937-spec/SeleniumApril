package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Redifftask1 {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void Form() throws InterruptedException {
		driver.manage().window().maximize();
		WebElement username=driver.findElement(By.xpath("//*[contains(@name,'name')and@ placeholder=\"Enter your full name\"]"));
		username.sendKeys("John David");
		 Thread.sleep(2000);
		WebElement email=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		email.sendKeys("John894");
		WebElement availability=driver.findElement(By.xpath("//*[@name='register_mail']/div/div[4]/input"));
		availability.click();
		WebElement password=driver.findElement(By.xpath("//*[@id='newpasswd']"));
		password.sendKeys("9876543");
		WebElement newpassword=driver.findElement(By.xpath("//*[@id='newpasswd1']"));
		newpassword.sendKeys("9876543");
		WebElement dayele=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select day= new Select(dayele);
		day.selectByValue("07");
		WebElement monthele=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select month= new Select(monthele);
		month.selectByVisibleText("SEP");
		WebElement yearele=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select year= new Select(yearele);
		year.selectByIndex(07);
		WebElement radio=driver.findElement(By.xpath("//*[@value='m']"));
		
		boolean r=radio.isSelected();
		if(r) {
			System.out.println("male is selected");
		}else {
			System.out.println("not selected");
			
		}
		radio.click();
		WebElement countryele=driver.findElement(By.xpath("//*[@id=\"country\"]"));
		Select country= new Select(countryele);
		country.selectByValue("99");
		WebElement cityele=driver.findElement(By.xpath("//*[contains(@name,'city')]"));
		Select city= new Select(cityele);
		city.selectByVisibleText("Cochin");
		WebElement recovery=driver.findElement(By.xpath("//*[@placeholder=\"Enter recovery email\"]"));
		recovery.sendKeys("john1233212");
		WebElement checkbox=driver.findElement(By.xpath("//*[@type='checkbox']"));
		checkbox.click();
		WebElement phonenumber=driver.findElement(By.xpath("//input[@id=\"mobno\"]"));
		phonenumber.sendKeys("546746748");
		WebElement securityques=driver.findElement(By.xpath("//*[contains(@name,'hintq')]"));
		Select security= new Select(securityques);
		security.selectByIndex(3);
		WebElement securityans=driver.findElement(By.xpath("//*[contains(@name,'hinta')]"));
		securityans.sendKeys("masala dosa");
		WebElement mname=driver.findElement(By.xpath("//*[contains(@name,'mothername')]"));
		mname.sendKeys("mariya");
		//WebElement submit=driver.findElement(By.xpath("//input[@id=\"Register\"]"));
		//submit.click();
		}}
		//*[contains(@name,'passwd') and @placeholder='Enter password']----for password.using contains
        //*[@id="country"]
