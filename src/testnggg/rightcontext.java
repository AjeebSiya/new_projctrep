package testnggg;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class rightcontext 
{
	
	WebDriver dv;
		
		@BeforeTest
		public void setss()
		{
			dv=new ChromeDriver();
			
		}
		@BeforeMethod
		public void urload()
		{
			dv.get("https://demo.guru99.com/test/simple_context_menu.html");
		}
		@Test
		public void right()
		{
			WebElement s = dv.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
			Actions act= new Actions(dv);
			act.contextClick(s);
			act.perform();
			
			WebElement ed = dv.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
			ed.click();
			dv.switchTo().alert().accept();
			WebElement k = dv.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
			act.doubleClick(k);
			act.perform();
			dv.switchTo().alert().accept();
			
		}

	}



