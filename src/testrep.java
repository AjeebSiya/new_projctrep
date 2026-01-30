


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class testrep {

	    public static void main(String[] args) {
	        
	        // Set path for ChromeDriver
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
	        
	        // Create Extent Report
	        ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReportDemo.html");
	        ExtentReports extent = new ExtentReports();
	        extent.attachReporter(spark);
	        
	        // Create test in report
	        ExtentTest test = extent.createTest("Google Page Test")
	                                .assignAuthor("Suriya")
	                                .assignCategory("Regression")
	                                .assignDevice("Chrome Browser");

	        WebDriver driver = new ChromeDriver();

	        try {
	            test.info("Launching Google.com");
	            driver.get("https://www.google.com");
	            test.pass("Opened Google successfully");

	            String title = driver.getTitle();
	            if (title.equalsIgnoreCase("Google")) {
	                test.pass("Title verified successfully");
	            } else {
	                test.fail("Title verification failed. Found: " + title);
	            }

	        } catch (Exception e) {
	            test.fail("Test failed due to: " + e.getMessage());
	        } finally {
	            driver.quit();
	            test.info("Browser closed");
	        }

	        // Finalize report
	        extent.flush();
	        System.out.println("✅ Extent Report generated successfully: ExtentReportDemo.html");
	    }
	}

