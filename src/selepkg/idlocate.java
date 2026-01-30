package selepkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class idlocate {
	
		ChromeDriver dr;
		@Before
		public void idbefore()
		{
			dr=new ChromeDriver();
			dr.get("https://www.facebook.com/");
		}
		@Test
		public void idtest()
		
		{
			 WebElement arun = dr.findElement(By.id("email"));
			arun.sendKeys("gfdyfhu");
			  //dr.findElement(By.id("email")).sendKeys("8523654333");
			 dr.findElement(By.id("pass")).sendKeys("abcd");
	      dr.findElement(By.name("login")).click();
	     

			
			
		
		}

	}



