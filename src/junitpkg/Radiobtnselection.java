package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobtnselection {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	

}
	@Test
	public void radiobtn() {
		WebElement radio=driver.findElement(By.xpath("//*[@value='m']"));
		boolean r=radio.isSelected();
		if(r) {
			System.out.println("male is selected");
		}else {
			System.out.println("not selected");
			
		}

}
	@Test
	public void logo() {
		WebElement logo=driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean l=logo.isDisplayed();
		if(l) {
			System.out.println("logo is present");
		}else {
			System.out.println("logo is not present");
		}
	}
	@Test
	public void accountbtn() {
	WebElement accountbtn = driver.findElement(By.xpath("//*[@id='Register']"));
	boolean a = accountbtn.isEnabled();
	if(a) {
		System.out.println("account btn is enabled");
	}else {
		System.out.println("account btn  not enabled");
	
	}}}
