package Test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Tesngpractise {
	
	
	@Test(groups= {"smoke"})
	public void Scenario1()
	{
		System.out.println("First test in Testng");
	}
	
	@Test
	public void Scenario2()
	{
		System.out.println("second test in Testng");
	}
	
	@BeforeSuite(alwaysRun=true)
	public void beforeStartingSuite()
	{
		System.out.println("Before starting any suite");
	}
	
	@AfterSuite
	public void afterEndingSuite()
	{
		System.out.println("After ending any suite");
	}

}
