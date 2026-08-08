package junitpkg;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktask {
	static ChromeDriver driver;
	@BeforeAll
	public static void setUp() {
		driver=new ChromeDriver();
	}
	@BeforeEach
	public void urlLoading() {
		
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void titleVerification() {
		String actualtitle=driver.getTitle();
		String exptitle="Facebook";
		
		if(actualtitle.equals(exptitle)) {
			System.out.println("pass, title is correct");
		}else {
			System.out.println("fail");
		}
	}
	@Test 
	public void textVerification() {
		String src=driver.getPageSource();
		if(src.contains("password")) {
			System.out.println("password is present");
		}else {
			System.out.println("password is not present");
		}
		
	}
	@AfterEach
	public void aftereachmthd()
	{
		System.out.println("check complete");
	}
	@AfterAll
	public static void tearDown() {
		driver.quit();
	}
	}


