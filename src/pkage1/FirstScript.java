package pkage1;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

	public static void main(String[] args) {
	
		//chromedriver();
		//edgedriver();
		//firefoxdriver();
		
		//to open browser
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.quit();// to cancel entire browser
		driver.close();// to close a tab

	}

}
