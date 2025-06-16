package Utilities;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class WaitUtility{
	
	public static void setImplicitWait(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(seconds,TimeUnit.SECONDS);
    }
	
	
	public static boolean waitForinVisibility(WebDriver driver, WebElement ele, int seconds)
	{
		return new WebDriverWait(driver,seconds)
    			.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	public static WebElement waitForClickability(WebDriver driver, WebElement ele, int seconds)
    {
    	return new WebDriverWait(driver,seconds)
    			.until(ExpectedConditions.elementToBeClickable(ele));
    }
    public static boolean waitForVisibility(WebDriver driver, WebElement element, int seconds)
    {
    	try 
    	{
            System.out.println("Checking visibility of element:"+element);
            new WebDriverWait(driver,seconds)
                .until(ExpectedConditions.visibilityOf(element));
            return true;
    	
    	
        }catch (Exception e) {
            System.err.println("An error occurred while checking visibility for element "+element +", Message"+ e.getMessage());
            return false;
        }
    }
    
    public static boolean waitForExpectedWindowCount(WebDriver driver, int seconds, int expectedFinalWindowCount)
    {
    	try 
    	{
            System.out.println("Waiting for expected window count");
            new WebDriverWait(driver,seconds)
            .until(ExpectedConditions.numberOfWindowsToBe(expectedFinalWindowCount));
            System.out.println("Expected number of windows (" + expectedFinalWindowCount + ") reached.");
            return true;
    	
    	
        }catch (Exception e) {
            System.err.println("An error occurred while Waiting for expected window count"+ e.getMessage());
            return false;
        }
    }
    

}
