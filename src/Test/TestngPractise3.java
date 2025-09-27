package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class TestngPractise3 {
	
	
	
	@Test(groups= {"smoke"})
	@Parameters({"url"})
	public void Scenario4(String url)
	{
		System.out.println("First test in Practise3"+url);
	}
	
	
	@Test(groups= {"smoke"},dependsOnMethods= {"Scenario4","Scenario6"})
	public void Scenario5()
	{
		System.out.println("Second test in Practise3");
	}
	
	@Test(groups= {"smoke"})
	public void Scenario6()
	{
		System.out.println("Third test in Practise3");
	}

}
