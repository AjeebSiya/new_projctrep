package selepkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathhh {
	
		ChromeDriver dr;
		@Before
		public void idbefore()
		{
			dr=new ChromeDriver();
			dr.get("https://register.rediff.com/register/register.php?FormName=user_details");
		}
		@Test
		public void redtest()
		{
			dr.findElement(By.xpath("html/body[1]/div[2]/div[2]/form/div/div[2]/input")).sendKeys("suriya");
		}

}
