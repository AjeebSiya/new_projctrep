package testnggg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class abcdd 
{
	ChromeDriver dv;
	@BeforeTest
	public void beforetests  ()
	{
	System.out.println("browserloanch");
	}
	@BeforeTest
	public void beforemeth()
	{
	System.out.println("url");
	}
	@Test (priority=1,dependsOnMethods="test2")
	public void test1()
	{
	System.out.println("test1");
	}        
	@Test(invocationCount=2)
	public void test2()
	{
	System.out.println("test2");  
	}
	@Test
	public void test3()
	{

	System.out.println("test3");
	}
	@AfterMethod
	public void aftermeth()
	{

	System.out.println("screenshort");

	}
	@AfterTest
	public void test5()
	{
	System.out.println("quit");

	}
}
