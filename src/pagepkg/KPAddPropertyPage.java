package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class KPAddPropertyPage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addproperty;
	
	@FindBy(xpath="//*[@id=\"proplabel\"]")
	WebElement propertylabel;
	
	@FindBy(xpath="//*[@id=\"propcategory\"]")
	WebElement propertycategory;
	
	@FindBy(xpath="//*[@id=\"propcost\"]")
	WebElement district;
	
	@FindBy(xpath="//*[@id=\"proplocation\"]")
	WebElement proplocation;
	
	@FindBy(xpath="//*[@id=\"propaddress\"]")
	WebElement propaddress;
	

	@FindBy(xpath="//*[@id=\"frm_property\"]/div[9]/div/div/iframe")
	WebElement iframe;
	
	@FindBy(xpath="/html/body")
	WebElement summary;
	
public KPAddPropertyPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

public void KPAddPropertyclick() {
	addproperty.click();
}
public void setlabel(String label) {
	propertylabel.sendKeys(label);
	
}
public void categoryselect() {
	Select option=new Select(propertycategory);
	option.selectByValue("3");
}
public void districtselect() {
	Select option=new Select(district);
	option.selectByValue("3");
}
public void locationselect() {
	Select option=new Select(proplocation);
	option.selectByValue("78");
}
public void setaddress(String addresset) {
	propaddress.sendKeys(addresset);
	
}
public void setiframe(String summary) {
	 
	
}

}
