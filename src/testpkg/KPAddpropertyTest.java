package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KPBaseClass;

public class KPAddpropertyTest extends KPBaseClass{
	
	@Test(priority=3)
	public void addPropertyClick() throws InterruptedException {
		Thread.sleep(2000);
		
		pp.KPAddPropertyclick();
	}
	@Test(priority=4)
	public void addLabel() {
		pp.setlabel("abcd property");
		
	}
	@Test(priority=5)
	public void addCategory() {
		pp.categoryselect();
		
	}
	@Test(priority=6)
	public void addLocatio() {
		pp.locationselect();
		
	}
	@Test(priority=7)
	public void addAddress() {
		pp.setaddress("kakkanad");
		
	}

}
