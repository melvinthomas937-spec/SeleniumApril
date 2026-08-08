package pkage1;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 ChromeDriver driver =new ChromeDriver();
 driver.get("https://www.google.com");
 String actualtitle=driver.getTitle();
 String exptitle="Google";
 System.out.println("actual title="+actualtitle);
 if(actualtitle.equals(exptitle)) {
	 System.out.println("pass");
 }else {
	 System.out.println("fail");
 }
 driver.quit();
 
 
	}

}
