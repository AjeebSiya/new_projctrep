package testnggg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testtsrep 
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
		dv.get("https://www.facebook.com/"); 
	}
	@Test
	public void actionssss()
	{
		WebElement fullname = dv.findElement(By.xpath("//*[@id=\"email\"]"));
		fullname.sendKeys("abcd");
		WebElement sec = dv.findElement(By.xpath("//*[@id=\"pass\"]"));
		
		
		Actions act=new Actions(dv);
		
		act.keyDown(fullname, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		act.keyDown(fullname, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		act.keyDown(sec, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.build().perform();
	}

}
