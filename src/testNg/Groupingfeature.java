package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Groupingfeature {
	ChromeDriver driver;
	@BeforeClass(alwaysRun=true)
	public void setUp() {
		driver=new ChromeDriver();
		System.out.println("browser opened");
		
	}
	@BeforeMethod(alwaysRun=true)
	public void urlloadind() {
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
   @Test(groups= {"smoke","sanity"})
   public void titleverification() {
	   String actualtitle=driver.getTitle();
	   String exptitle="Rediffmail Free Unlimited Storage";
	   System.out.println("Actual title= "+actualtitle);
	   if(actualtitle.equals(exptitle)) {
		   System.out.println("pass");
	   }else {
		   System.out.println("fail");
	   }
	   
   }
   @Test(groups= {"sanity","regression"})
   public void logodisplay() {
	   WebElement logo=driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean l=logo.isDisplayed();
		if(l) {
			System.out.println("logo is present");
		}else {
			System.out.println("logo is not present");
		}
	   
   }
   @Test(groups= {"regression"})
   public void buttonenable() {
	   WebElement accountbtn = driver.findElement(By.xpath("//*[@id='Register']"));
		boolean a = accountbtn.isEnabled();
		if(a) {
			System.out.println("account btn is enabled");
		}else {
			System.out.println("account btn  not enabled");
   }
		
   }@AfterMethod
   public void aftermethod() {
	   System.out.println("report");
   }
   @AfterClass
   public void teardown() {
	   System.out.println("browser closed");
   }
   
}
