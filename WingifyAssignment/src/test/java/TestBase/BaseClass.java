package TestBase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import Utilities.ConfigReader;
import Utilities.WaitUtility;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public WebDriver driver;
	public static Logger logger;
	
	@BeforeClass
	@Parameters({"os","browser"})
	public void setUp(String os,String browser)
	{
		logger =LogManager.getLogger(this.getClass());
		logger.info("Values passed - Execution Env: Local, "+"OS : "+os+", Browser: "+browser);
		System.out.println("Browser: ===== " + browser);
		switch(browser.toLowerCase())
			{
			case "chrome": WebDriverManager.chromedriver().clearDriverCache().setup();
			ChromeOptions options = new ChromeOptions();
	        options.addArguments("--no-sandbox");
	        options.addArguments("--disable-dev-shm-usage");
	        options.addArguments("--disable-gpu");
	        options.addArguments("--start-maximized");

	        driver = new ChromeDriver(options);
				driver=new ChromeDriver();
				break;
			case "edge":WebDriverManager.firefoxdriver().setup();
				driver=new EdgeDriver();break;
			case "firefox":
				driver=new FirefoxDriver();break;
			default : 
				logger.info("No matching browser");
				//throw new IllegalArgumentException("Invalid browser name provided: " + browser);
			}
		
		try
		{
			System.out.println("Driver: ===== " + driver);
			driver.manage().deleteAllCookies();
			WaitUtility.setImplicitWait(driver, 10);
			String url=ConfigReader.getPropertyValue("appURL");
			driver.get(url);
			driver.manage().window().maximize();
			logger.info("=====Browser launched and navigated to URL: ===== " + url);
			System.out.println("=====Browser launched and navigated to URL: ===== " + url);
			
		}
		catch(Exception e)
		{
			System.out.println("=====Error: ===== ");
			logger.error("Error during browser launch");
			throw new RuntimeException("Failed to launch browser:"+e.getMessage(),e);
			
		}
	}
	@AfterClass
	public void teardown()
	{
		try
		{
			if(driver!=null)
			{
				driver.quit();
				System.out.println("Driver closed successfully");
				logger.info("Test teardown completed and browser closed");
			}
		}
		catch(Exception e)
		{
			logger.info(e.getMessage());
			logger.info("No valid driver found");
			System.out.println("No valid driver found");
		}
		finally
		{
			driver=null;
			logger.info("Driver instance set to null");
			System.out.println("Driver instance set to null");
		}
	}
}
