package PageObjects;

import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utilities.WaitUtility;

public class IndexPage extends BasePage{
	public IndexPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='loadingAnimation']")
	WebElement loadingAnimation;
	
	@FindBy(xpath="//div[@id='mainContent']")
	WebElement mainContentHeading;
	
	@FindBy(xpath="//button[@id='dreamButton']")
	WebElement myDreamsButton;
	
	public boolean checkVisibilityAndInvisibilityOfAnimation() 
	{
		boolean animationVisible=false;
		boolean animationInVisible=false;
		boolean animationVisibleAndInVisible=false;
		try
		{
		WaitUtility.waitForVisibility(driver, loadingAnimation, 10);
		animationVisible=true;
		System.out.println("Animation is now visible.");
		System.out.println("Waiting for 3 secs....");
		Thread.sleep(3000);
		if(animationVisible)
		{
			WaitUtility.waitForinVisibility(driver, loadingAnimation, 10);
			System.out.println("Animation is Invisible after 3 secs.");
			animationInVisible=true;
		}
		if(animationVisible & animationInVisible) 
		{
			animationVisibleAndInVisible=true;
			System.out.println("Animation was visible become invisible within 3 secs");
		}
		return animationVisibleAndInVisible;
		}
		catch(Exception e)
		{
			if (animationVisible && !animationInVisible) {
                System.out.println("Timeout: Animation was visible but did not become invisible within 3 secs");
            } else {
                System.out.println("Timeout: Animation did not become visible within 3 secs");
            }
		return animationVisibleAndInVisible;  
		}
		
	}
	
	
	
	public boolean checkVisibilityOfMainContent()
	{
		WaitUtility.waitForVisibility(driver, mainContentHeading, 10);
		return true;
	}
	public boolean checkVisibilityOfMyDreamsButton()
	{
		WaitUtility.waitForVisibility(driver, myDreamsButton, 10);
		return true;
	}
	
	public void clickMyDreamsButton()
	{
		WaitUtility.waitForClickability(driver, myDreamsButton, 10);
		myDreamsButton.click();
	}
	
	public Set<String> clickMyDreamsAndGetNewTabUrls()
	{
		String parentWindow=driver.getWindowHandle();
		Set<String> windowsAlreadyOpened=driver.getWindowHandles();
		int noOfWindowsAlreadyOpened=windowsAlreadyOpened.size();		
		System.out.println("noOfWindowsAlreadyOpened:"+noOfWindowsAlreadyOpened);
		
		WaitUtility.waitForClickability(driver, myDreamsButton, 10);
		myDreamsButton.click();
		System.out.println("Clicked My Dreams Button");
		
		boolean expectedFinalWindowCountReached=WaitUtility.waitForExpectedWindowCount(driver, 10, noOfWindowsAlreadyOpened+2);
		
		
		Set<String> AllWindowsOpenedAfterClick=driver.getWindowHandles();
		
		Set<String> newWindowHandles = new HashSet<>(AllWindowsOpenedAfterClick);
        newWindowHandles.removeAll(windowsAlreadyOpened);
        
        int totalWindowCountAfterClick=AllWindowsOpenedAfterClick.size();
        System.out.println("totalWindowCountAfterClick " + totalWindowCountAfterClick);
		
        int newWindowCount=newWindowHandles.size();
        System.out.println("newWindowCount " + newWindowCount);
	
	
		if(newWindowCount!=2)
		{
			System.out.println("Expected 2 new tabs/windows, but found " + newWindowHandles.size());
			return new HashSet<>();
		}
		
		Set<String> actualNewWindowURLs=new HashSet<>();
		for(String s:newWindowHandles)
		{
			String currentWindowUrl= driver.switchTo().window(s).getCurrentUrl();
			actualNewWindowURLs.add(currentWindowUrl);
			System.out.println("Detected new tab URL: " + currentWindowUrl);
		}
		driver.switchTo().window(parentWindow);
        System.out.println("Switched back to original window: " + parentWindow);

        return actualNewWindowURLs;
		
		
	
	}

}
