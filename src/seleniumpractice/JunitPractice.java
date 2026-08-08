package seleniumpractice;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitPractice {
	static ChromeDriver driver;
	
	@BeforeAll
	public static void setUp() {
		driver =new ChromeDriver();
	}
	@BeforeEach
	public void urlLoading() {
		driver.get("https://www.google.com");
	}
	
	@Test
	public void titleVerification() {
		String actualtitle =driver.getTitle();
		String expectedtitle="Google";
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("title verification passed");
		}else {
			System.out.println("title verification failed");
		}
		
	}
	@Test
	public void contentVerification() {
		String pagesource=driver.getPageSource();
		if(pagesource.contains("images")) {
			System.out.println("image text is present");
		}else {
			System.out.println("image text is not present");
		}
	}
	@AfterEach
	public void aftereachmthd()
	{
		System.out.println("report");
	}
	@AfterAll
	public static void tearDown() {
		driver.quit();
	}

}
