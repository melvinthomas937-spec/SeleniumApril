package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestngDemo {
	ChromeDriver driver;
	@BeforeClass
	
		public void setUp() {
			driver=new ChromeDriver();
		}
	
	@BeforeMethod
	public void urlloading(){
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test(priority=3,dependsOnMethods= {"test3"})
	public void test1() {
		String titlename=driver.getTitle();
        String exptitle="Rediffmail Free Unlimited Storage";
		
		if(titlename.equals(exptitle)) {
			System.out.println("pass, title is correct");
		}else {
			System.out.println("fail");
		}
	}
	@Test(priority=2,enabled=false)

		public void test2() {
			WebElement accountbtn = driver.findElement(By.xpath("//*[@id='Register']"));
			boolean a = accountbtn.isEnabled();
			if(a) {
				System.out.println("account btn is enabled");
			}else {
				System.out.println("account btn  not enabled");
	}
		}
	@Test(priority=1)
	public void test3() {
		WebElement logo=driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean l=logo.isDisplayed();
		if(l) {
			System.out.println("logo is present");
		}else {
			System.out.println("logo is not present");
		}
	}
	@AfterMethod
	public void aftermthd() {
		System.out.println("just report");
	}
	@AfterClass
	public void tearDown() {
		System.out.println("browserclose");
	}
	
}


