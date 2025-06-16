package PageObjects;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utilities.WebDriverUtility;

public class DreamsDiaryPage extends BasePage 
{
	public DreamsDiaryPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//table[@id='dreamsDiary']/tbody/tr")
	List<WebElement> tableBodyRows;
	
	@FindBy(xpath="//table[@id='dreamsDiary']/tbody/tr/td[3]")
	List<WebElement> dreamTypeCol;
	
	@FindBy(xpath="//table[@id='dreamsDiary']/tbody/tr/td")
	List<WebElement> tableBodyValues;
	
	@FindBy(xpath="//table[@id='dreamsDiary']/tbody/tr/td[1]")
	List<WebElement> dreamNameValues;
	
	@FindBy(xpath="//table[@id='dreamsDiary']/tbody/tr/td[2]")
	List<WebElement> daysAgo;
	
	public long dreamsThisWeek()
	{
		long days= daysAgo.stream()
									.map(WebElement::getText)
									.map(text->text.substring(0, text.indexOf(" ")))
									.map(Integer::parseInt)
									.filter(n->n<8)
									.count();
				
		return days;
	}
	public Map<String, Long> getDreamTypeColValues()
	{
		
		//Set<String> dreamType=new HashSet<>();
		Map<String, Long> dreamTypeAndCount=new HashMap<String, Long>();
		long Good=0,Bad=0;
		for(int i=0;i<tableBodyRows.size();i++)
		{
				String dreamtypeValue= dreamTypeCol.get(i).getText();
				
								
				if(dreamtypeValue.equalsIgnoreCase("Good"))
				{
					Good++;
				}
				else if(dreamtypeValue.equalsIgnoreCase("Bad"))
				{
					Bad++;
				}
				else
				{
					System.out.println("Invalid dream type");
				}
				
		}
		dreamTypeAndCount.put("Good Dreams", Good);
		dreamTypeAndCount.put("Bad Dreams", Bad);
		
		int totalDreams=rowCount();
		long longTotalDreams=totalDreams;
		dreamTypeAndCount.put("Total Dreams", longTotalDreams);
		dreamTypeAndCount.put("Recurring Dreams", getRecurringDreamsCount());
		dreamTypeAndCount.put("Dreams This Week", dreamsThisWeek());
		System.out.println("Map:-----"+dreamTypeAndCount);
		return dreamTypeAndCount;
		
	}
	public int rowCount()
	{
		return tableBodyRows.size();
	}
	public Long getRecurringDreamsCount()
	{
		
		 int recurringDreamsCount=dreamNameValues.stream()
                .map(WebElement::getText) // Extract text from each WebElement
                .collect(Collectors.groupingBy(s -> s, Collectors.counting())) // Group by text and count occurrences
                .entrySet().stream() // Convert the map entries to a stream
                .filter(entry -> entry.getValue() > 1) // Filter to keep only entries where count is > 1 (duplicates)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)).size();
		 long reccDrCount=recurringDreamsCount;
		 return reccDrCount;
	}
	public List<String> verifyAllRowsAreFilledForAllCols()
	{
		List<String> values=new ArrayList<>();
		for(WebElement ele:tableBodyValues)
		{
			values.add(ele.getText());
			System.out.println("Val :"+ele.getText());
		}
		return values;
	}
	public Set<String> checkDreamType()
	{
		
		Set<String> actualDreamType=new HashSet<>();
		
		for(WebElement dreamtype:dreamTypeCol)
		{
			actualDreamType.add(dreamtype.getText());
		}
		return actualDreamType;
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
	public Map<String,Long> countOfDreamTypes()
	{
		Set<String> dreamTypes=checkDreamType();
		Map<String, Long> map=dreamTypes.stream()
										.collect(Collectors.groupingBy(s->s,Collectors.counting()));
		return map;
	}
}
