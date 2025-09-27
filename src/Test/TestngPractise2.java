package Test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngPractise2 {
	
	
	@Test
	public void Scenario3()
	{
		System.out.println("First test in Practise2");
	}

	
	@BeforeTest
	public void beforeStartingTest()
	{
		System.out.println("Before starting any test as per tengng xml");
	}
	
	
	@AfterTest
	public void afterEndingTest()
	{
		System.out.println("After ending any test as per tengng xml");
	}
	
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After ending any method with in a class");
	}
	
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before starting any method with in a class");
	}
	
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Befrore starting any  class");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("After ending any  class");
	}
}
