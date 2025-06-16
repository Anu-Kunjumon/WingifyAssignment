package Listener;

import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseClass;
import Utilities.ScreenshotUtility;



public class TestListener extends BaseClass implements ITestListener {

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	@Override
	public void onStart(ITestContext context) 
	{
		Date currentDate= new Date();
		String reportName=currentDate.toString().replace(" ", "-").replace(":", "-");
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"\\extentReports\\"+reportName+".html");
		sparkReporter.config().setDocumentTitle("OpenCart Autmation Report");
		sparkReporter.config().setReportName("Functional Test");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent= new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Computer", "localhost");
		extent.setSystemInfo("Env", "QA");
		extent.setSystemInfo("Tester", "Anu");
		
	}
	@Override
    public void onTestStart(ITestResult result) {
        // Create test in Extent report at the start of each test method
        test = extent.createTest(result.getMethod().getMethodName()); // Use method name for test
        test.assignCategory(result.getMethod().getRealClass().getSimpleName()); // Assign test class as category
       
	}
	
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		test=extent.createTest(result.getName());
		test.log(Status.PASS, "Testcase PASSED:"+ result.getMethod().getMethodName());
	}
	@Override
	public void onTestFailure(ITestResult result)
	{
	test=extent.createTest(result.getName());
	test.log(Status.FAIL, "Testcase FAILED:"+ result.getMethod().getMethodName());
	test.log(Status.FAIL, "Testcase FAILED reason:"+result.getThrowable());
	
	String testMethodname=result.getMethod().getMethodName();
	logger.error("Test FAILED: "+testMethodname);
	logger.error("Failure reason: "+result.getThrowable());
	
	try {
		WebDriver driver = ((BaseClass) result.getInstance()).driver;
		String screenshotPath=ScreenshotUtility.screenshot(driver,testMethodname);
		logger.info("Screenshot saved at: "+screenshotPath);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		logger.error("Failed to capture screenshot for failed test: {}", testMethodname, e);
		e.printStackTrace();
	}
	}
	@Override
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, "Testcase SKIPPED:"+ result.getMethod().getMethodName());
	}
	@Override
	public void onFinish(ITestContext context)
	{
		if(extent!=null)
		{
		extent.flush();
		}
	}
}
