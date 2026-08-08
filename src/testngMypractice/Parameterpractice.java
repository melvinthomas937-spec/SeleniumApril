package testngMypractice;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterpractice {
	@Parameters("v")
	@Test
	public void parameter(String v) {
		System.out.println("value is :"+v);
	}

}
