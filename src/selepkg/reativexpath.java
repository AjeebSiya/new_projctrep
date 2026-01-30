package selepkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class reativexpath {
	
		ChromeDriver dr;
		@Before
		public void idbefore()
		{
			dr=new ChromeDriver();
			dr.get("https://mail.rediff.com/cgi-bin/login.cgi");
		}
		@Test
		public void idtest()
		
		{
		  WebElement obj1 = dr.findElement(By.xpath("//input[@name='login']"));
				 obj1.sendKeys("sana@gmail.com");
			dr.findElement(By.xpath("//input[@name='passwd']")).sendKeys("hgk");
			
		
		}

	}


