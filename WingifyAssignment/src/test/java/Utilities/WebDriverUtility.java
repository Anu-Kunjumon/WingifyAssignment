package Utilities;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	
	public static void mouseHoverAndClick(WebDriver driver, WebElement target)
	{
		new Actions(driver).moveToElement(target).click().build().perform();;
	}
	public static Object executeJS(WebDriver driver, String script, Object... args) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return js.executeScript(script, args);
    }
	public static void scrollIntoView(WebDriver driver, WebElement element) {
        executeJS(driver, "arguments[0].scrollIntoView(true);", element);
    }
	// Wait for page to load completely
    public static void waitForPageLoad(WebDriver driver, int seconds) {
        new WebDriverWait(driver, seconds).until(
            webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }
    public static void switchToTab(WebDriver driver, String windowHandle)
    {
    	driver.switchTo().window(windowHandle);
    }

	
}
