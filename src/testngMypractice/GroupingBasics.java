package testngMypractice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GroupingBasics {
@BeforeClass(alwaysRun = true)
	
	public void setUP() {
		System.out.println("browser open");
		
	}
	@BeforeMethod (alwaysRun = true)
	public void urlloading(){
		System.out.println("url loaded");
		
	}
	@Test(groups = {"sanity"})
	public void test1() {
		System.out.println("employyee");
	}
	@Test(groups = {"sanity","smoke"})
	public void test2() {
		System.out.println("age");
	}
	@Test(groups = {"smoke","regression"})
	public void test3() {
		System.out.println("department");
	}@Test(groups = {"smoke"})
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