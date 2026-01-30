package selepkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class nameloct {
	
		WebDriver dv;
		@Before
		public void setbefore()
		{
			dv=new ChromeDriver();
			dv.get("http://www.google.com");
		}
		@Test
		public void testmet()
		{
			dv.findElement(By.name("q")).sendKeys("selenium",Keys.ENTER);
			
		}
	}



