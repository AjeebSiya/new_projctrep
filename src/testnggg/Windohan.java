package testnggg;


	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WindowType;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	public class Windohan 
	{
		WebDriver dv;
		@BeforeTest
		public void ddbtest  ()
		{
			dv=new ChromeDriver();
		}
		@BeforeMethod
		public void ddbmeth()
		{
			dv.get("https://www.demo.guru99.com/popup.php");
		}
		@Test
		public void windtest()
		{
			String parentwindow = dv.getWindowHandle();
			System.out.println("parent window Title ="  + dv.getTitle());
			dv.findElement(By.xpath("/html/body/p[1]/a")).click();
			
			//dv.manage().window().maximize();
			
			  Set<String> allwindowhandles = dv.getWindowHandles();
			
			for(String handle:allwindowhandles) 
				{
					System.out.println(handle);
				
					if(!handle.equalsIgnoreCase(parentwindow))
					{
						dv.switchTo().window(handle);
						dv.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("sanams@gmail.com");
						dv.findElement(By.xpath("/html/body/form/table/tbody/tr[6]/td[2]/input")).click();
					
						dv.switchTo().window(parentwindow);
						//dv.close();

					}
					//dv.switchTo().newWindow(WindowType.WINDOW);
					//dv.get("https://www.demo.guru99.com/popup.php");
					//dv.switchTo().newWindow(WindowType.TAB);
					//dv.get("https://www.demo.guru99.com/popup.php");
				
				}
			/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input
		}

	}



