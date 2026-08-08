package junitpkg;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	
	public void linkcount() {
		List<WebElement>allurl=driver.findElements(By.tagName("a"));
		System.out.println("total link count is "+allurl.size());
		
		for(WebElement v:allurl) {
			
			String s=v.getAttribute("href");
			String text=v.getText();
			System.out.println(s+"---------"+text);
			
		}
		
	}
}
