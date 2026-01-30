package selepkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class contentverif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				// TODO Auto-generated method stub
				ChromeDriver driver=new ChromeDriver();
				driver.get("https://www.google.com");
				String s=driver.getPageSource();
				if(s.contains("Gmail"))
				{
					System.out.println("pass");
				}
				else
				{
					System.out.println("fail");
				}
			}

		}


	