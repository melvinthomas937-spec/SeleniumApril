package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Groupingtng {
	
	ChromeDriver driver;
	@BeforeClass(alwaysRun=true)
	
		public void setUp() {
			driver=new ChromeDriver();
			System.out.println("browser opened");
		}
	
	@BeforeMethod(alwaysRun=true)
	public void urlloading(){
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test(groups= {"smoke","sanity"})
	public void test1() throws InterruptedException {
		Thread.sleep(2000);
		String titlename=driver.getTitle();
        String exptitle="Rediffmail Free Unlimited Storage";
		
		if(titlename.equals(exptitle)) {
			System.out.println("pass, title is correct");
		}else {
			System.out.println("fail");
		}
	}
	@Test(groups= {"smoke","sanity","regression"})

		public void test2() throws InterruptedException {
		Thread.sleep(2000);
			WebElement accountbtn = driver.findElement(By.xpath("//*[@id='Register']"));
			boolean a = accountbtn.isEnabled();
			if(a) {
				System.out.println("account btn is enabled");
			}else {
				System.out.println("account btn  not enabled");
	}
		}
	@Test(groups= {"smoke"})
	public void test3() {
		WebElement logo=driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean l=logo.isDisplayed();
		if(l) {
			System.out.println("logo is present");
		}else {
			System.out.println("logo is not present");
		}
	}
	@Test(groups= {"smoke","regression"})
	public void test4() {
		System.out.println("printtest4");
	}
	@Test(groups= {"smoke"})
	public void test5() {
		System.out.println("printtest5");
	}
	@AfterMethod(alwaysRun=true)
	public void aftermthd() {
		System.out.println("just report");
	}
	@AfterClass(alwaysRun=true)
	public void tearDown() {
		System.out.println("browserclose");
	}
	
	
	
	
	
	
	
	
	

}
