package TestCases;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.DreamsDiaryPage;
import PageObjects.DreamsTotalPage;
import PageObjects.IndexPage;
import TestBase.BaseClass;
import Utilities.ConfigReader;



public class IndexPageTest extends BaseClass {
	@Test
	public void indexTest() throws InterruptedException
	{
		System.out.println("Test started");
		logger.info("Testcase started: loginTest");
		IndexPage ip=new IndexPage(driver);
		boolean visibilityAndInvisibilityOfAnimation=ip.checkVisibilityAndInvisibilityOfAnimation();
		Assert.assertTrue(visibilityAndInvisibilityOfAnimation);
		logger.info("Animation visible and after 3 secs it became invisible.");
		System.out.println("Animation visible and after 3 secs it became invisible.");
		boolean mainContent=ip.checkVisibilityOfMainContent();
		Assert.assertTrue(mainContent);
		System.out.println("Main Content is visible");
		logger.info("Main Content is visible");
		
		//Click My Dreams button and Verify URLs
		Set<String> actualNewURLs=ip.clickMyDreamsAndGetNewTabUrls();
		System.out.println("actualNewURLs");
		System.out.println("actualNewURLs"+actualNewURLs);
		Set<String> expectedNewUrls=new HashSet<>(Arrays.asList
				(ConfigReader.getPropertyValue("appURL")+ConfigReader.getPropertyValue("dreams-DiaryPath"),
				 ConfigReader.getPropertyValue("appURL")+ConfigReader.getPropertyValue("dreams-totalPath")
				));
		System.out.println("expectedNewUrls");
		System.out.println("expectedNewUrls"+expectedNewUrls);
		//Assertions
		//1.No.of.tabs opened
		Assert.assertEquals(actualNewURLs.size(), expectedNewUrls.size(),"Mismatch in the number of new tabs opened.");
		System.out.println("Number of new tabs opened is correct. Expected count:" + expectedNewUrls.size() + "\n" +
	            "Actual Count:" + actualNewURLs.size());
		logger.info("Number of new tabs opened is correct. Expected count:" + expectedNewUrls.size() + "\n" +
	            "Actual Count:" + actualNewURLs.size());
		//2.URL check
		
		Assert.assertTrue(expectedNewUrls.containsAll(actualNewURLs) &&  actualNewURLs.containsAll(expectedNewUrls),"Expected URLs:" + expectedNewUrls + "\n" +
	            "Actual URLs:" + actualNewURLs);
		logger.info("Tab URLs match. Expected URLs:" + expectedNewUrls + "\n" +
	            "Actual URLs:" + actualNewURLs);
		
		System.out.println("Tab URLs match. Expected URLs:" + expectedNewUrls + "\n" +
	            "Actual URLs:" + actualNewURLs);
		
	}
	@Test(dependsOnMethods="indexTest")
	public void DreamDiaryTest()
	{
		
		DreamsDiaryPage dp=new DreamsDiaryPage(driver);
		boolean switchedTo=dp.switchToTab("Dreams Diary");
		
		Assert.assertTrue(switchedTo);
		logger.info("Switched to :Dreams Diary");
		System.out.println("Switched to :Dreams Diary");
		
		
		int actualRowCount=dp.rowCount();
		int expecedRowCount=10;
		
		Assert.assertEquals(actualRowCount, expecedRowCount,"Dream entries Expected :" + expecedRowCount + "\n" +
	            "Actual :" + actualRowCount);
		logger.info("Dream entries row count:" + actualRowCount);
		System.out.println("Dream entries row count:" + actualRowCount);
		
		Set<String> actualDreamTypeList=dp.checkDreamType();
		Set<String> expectedDreamTypeList=new HashSet<String>();
		expectedDreamTypeList.add("Good");
		expectedDreamTypeList.add("Bad");
		
		Assert.assertTrue(expectedDreamTypeList.containsAll(actualDreamTypeList),"Dream entries Expected :" + expectedDreamTypeList + "\n" +
	            "Actual :" + actualDreamTypeList);
		System.out.println("Dream entry contains the values:"+actualDreamTypeList+" only");
		logger.info("Dream entry contains the values:"+actualDreamTypeList+" only");
		
		List<String> actualValues=dp.verifyAllRowsAreFilledForAllCols();
		Assert.assertTrue(!actualValues.contains(null),"Dream entry contains values in all columns:"+actualValues);
		System.out.println("Dream entry contains values in all columns:"+actualValues);
		logger.info("Dream entry contains values in all columns:"+actualValues);
	}
	
	@Test(dependsOnMethods="DreamDiaryTest")
	public void StatsTest()
	{
		DreamsDiaryPage dp=new DreamsDiaryPage(driver);
		Map<String,Long> ExpectedDreamTypesAndCount=dp.getDreamTypeColValues();
		System.out.println("ExpectedDreamTypesAndCount:"+ExpectedDreamTypesAndCount);
		logger.info("ExpectedDreamTypesAndCount:"+ExpectedDreamTypesAndCount);
		
		boolean switchedTo=dp.switchToTab("Dreams Total");
		Assert.assertTrue(switchedTo);
		System.out.println("Switched to :Dreams Total");
		logger.info("Switched to :Dreams Total");
		
		DreamsTotalPage dt=new DreamsTotalPage(driver);
		Map<String,Long> ActualDreamTypesAndCount=dt.getDreamTypeColValues();
		System.out.println("ActualDreamTypesAndCount:"+ActualDreamTypesAndCount);
		logger.info("ActualDreamTypesAndCount:"+ActualDreamTypesAndCount);
		
		Assert.assertTrue(ExpectedDreamTypesAndCount.equals(ActualDreamTypesAndCount));
		System.out.println("Dream types and counts are same");
		logger.info("Dream types and counts are same");
	}
	
}
