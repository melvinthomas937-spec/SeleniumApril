package junitpkg;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	static ChromeDriver driver;
	@BeforeAll
	public static void setUp() {
		driver=new ChromeDriver();
	}

@BeforeEach
public void urlLoading() {
	
	driver.get("https://www.google.com");
}
@Test
public void titleVerification() {
	String actualtitle=driver.getTitle();
	String exptitle="Google";
	
	if(actualtitle.equals(exptitle)) {
		System.out.println("pass");
	}else {
		System.out.println("fail");
	}
}
	@Test 
	public void textVerification() {
		String src=driver.getPageSource();
		if(src.contains("Gmail")) {
			System.out.println("gmail is present");
		}else {
			System.out.println("gmail is not present");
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