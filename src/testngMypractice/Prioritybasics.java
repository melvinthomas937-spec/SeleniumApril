package testngMypractice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Prioritybasics {
	@BeforeClass
	
	public void setUP() {
		System.out.println("browser open");
		
	}
	@BeforeMethod 
	public void urlloading(){
		System.out.println("url loaded");
		
	}
	@Test(priority=4,invocationCount = 3)
	public void test1() {
		System.out.println("employyee");
	}
	@Test(priority=3)
	public void test2() {
		System.out.println("age");
	}
	@Test(priority=2)
	public void test3() {
		System.out.println("department");
	}@Test(priority=1,dependsOnMethods = {"test2"})
	public void test4() {
		System.out.println("salary");
	}
	@AfterMethod 
	public void aftermthd(){
		System.out.println("after method details, report");
    }@AfterClass
	public void teardown() {
	System.out.println("browser closed");
}
	

}
