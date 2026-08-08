package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode {
	ChromeDriver driver;
	@BeforeEach
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
}
	@Test
	public void test()throws Exception {
		String link=driver.getCurrentUrl();
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200) {
			System.out.println("successfull---response code is 200");
		}else {
			System.out.println("other response code"+ code);
		}
	}
	
	
	
	
	}
