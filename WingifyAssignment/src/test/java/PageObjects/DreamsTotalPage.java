package PageObjects;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utilities.WebDriverUtility;

public class DreamsTotalPage extends BasePage
{
	public DreamsTotalPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//tbody/tr")
	List<WebElement> dreamsTypeTableRows;
	
	@FindBy(xpath="//thead//th")
	List<WebElement> dreamsTypeTableCols;
	
	
	@FindBy(xpath="//tbody/tr/td[1]")
	List<WebElement> dreamsTypeColValues;
	
	@FindBy(xpath="//tbody/tr/td[2]")
	List<WebElement> TotalCountColValues;
	
	public Map<String, Long> getDreamTypeColValues()
	{
		
		//Set<String> dreamType=new HashSet<>();
		Map<String, Long> dreamTypeAndCount=new HashMap<String, Long>();
		
		for(int i=1;i<=dreamsTypeTableRows.size();i++)
		{
				String dreamtypeValue= driver.findElement(By.xpath("//tbody//tr["+i+"]/td[1]")).getText();
				String totalcountValue= driver.findElement(By.xpath("//tbody//tr["+i+"]/td[2]")).getText();
				Long totalcountvalue=Long.parseLong(totalcountValue);
				
				if(dreamtypeValue.contains("Good"))
				{
					dreamTypeAndCount.put(dreamtypeValue, totalcountvalue);
				}
				else if(dreamtypeValue.contains("Bad"))
				{
					dreamTypeAndCount.put(dreamtypeValue, totalcountvalue);
				}
				else
				{
					dreamTypeAndCount.put(dreamtypeValue, totalcountvalue);
				}
				
		}
		return dreamTypeAndCount;
	}
	public boolean switchToTab(String switchTowindowTitle)
	{
		Set<String> allWindowHandles=driver.getWindowHandles();
		
		boolean switched=false;
		for(String windowHandle:allWindowHandles)
		{
			WebDriverUtility.switchToTab(driver, windowHandle);
			String title=driver.getTitle();
			//System.out.println("Switched to :"+title+","+switchTowindowTitle);
			if(title.equalsIgnoreCase(switchTowindowTitle))
			{
				switched=true;
				System.out.println("Switched to :"+title);
				break;
			}
			
			
		}
		
		return switched;
		
	}
	
}
