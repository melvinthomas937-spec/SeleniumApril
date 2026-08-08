package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KPBaseClass;
import pagepkg.KPLoginPage;

public class KPLoginTest extends KPBaseClass {
	@Test(priority=1)
	public void login() {
		
		lp.setValues("checkforbugs5678@gmail.com", "bugofbug@777");
		lp.loginClick();
	}
	@Test(priority=2)
	public void titleVerification() {
		String title=lp.titleVerify();
		Assert.assertEquals(title, "Post your Property - Login | Keralaproperty");
	}

}
