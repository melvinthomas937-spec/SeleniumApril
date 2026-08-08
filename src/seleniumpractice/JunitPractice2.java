package seleniumpractice;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitPractice2 {
	 static ChromeDriver driver;
	 @BeforeAll
	 public static void setUp() {
		 driver=new ChromeDriver();
	 }
	 @BeforeEach
	 public void urlLoad() {
		 driver.get("https://www.youtube.com");
	 }
	 @Test
	 public void titleVerification() {
		 String actualtitle=driver.getTitle();
		 String expectedtitle="YouTube";
		 if(actualtitle.contentEquals(expectedtitle)) {
			 System.out.println("title verification successful");
		 }else {
			 System.out.println("title verification failed");
		 }
	 }
	 @Test
	 public void contentVerification() {
		 String content=driver.getPageSource();
		 if(content.contains("Home")) {
			 System.out.println("content is present");
		 }else {
			 System.out.println("content is not present");
		 }
	 }
	 @AfterEach
	 public void aftereachMthd() {
		 System.out.println("report");
	 }
	@AfterAll
	public static void tearDown() {
		
	}
	

}
