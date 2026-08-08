package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPLoginPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement usernamefield;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement passwordfield;
	
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement loginbutton;
	
	public KPLoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String username, String password) {
		usernamefield.sendKeys(username);
		passwordfield.sendKeys(password);
	}
	public void loginClick() {
		loginbutton.click();
	}
	public String titleVerify() {
		return driver.getTitle();
	}
	
	
	
	
}
