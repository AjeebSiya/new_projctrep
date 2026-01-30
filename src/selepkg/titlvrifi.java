package selepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class titlvrifi {

	public static void main(String[] args) {
		
				WebDriver driver;
				
			 driver=new ChromeDriver();
				
				driver.get("https://www.google.com");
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

		}
