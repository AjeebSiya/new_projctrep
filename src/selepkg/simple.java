package selepkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class simple {
	WebDriver driver;
	@Before
	public  void setup()
	{
		 driver=new ChromeDriver();
			
			driver.get("https://www.google.com");
	}
	@Test
	public void test1()
	{
		String actual=driver.getTitle();
		System.out.println(actual);
		String exp="google";
		if(actual.equalsIgnoreCase(exp))
	{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
	}
	@After 
	public void afterrrr()
	{
		driver.close();
	}

}
