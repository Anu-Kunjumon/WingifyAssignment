package Utilities;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {
	public static String screenshot(WebDriver driver, String testname) throws IOException
	{
		if (driver == null) 
		{
			throw new RuntimeException("WebDriver is null. Cannot take screenshot.");
		}
		
		Date currentdate=new Date();
		String screenshotfilename=testname+currentdate.toString().replace(":", "-").replace(" ", "-");
		
		try
		{
			TakesScreenshot ts=(TakesScreenshot)driver;
			File source=ts.getScreenshotAs(OutputType.FILE);
			File destination=new File(System.getProperty("user.dir")+"\\screenshots\\"+screenshotfilename+".jpg");
			FileUtils.copyFile(source, destination);
			System.out.println("Screenshot captured: " + destination.getAbsolutePath());
            return destination.getAbsolutePath(); // can be used in reporting
		}
		catch (IOException e)
		{
			throw new RuntimeException("Failed to capture screenshot: " + screenshotfilename, e);
		}
		
	}

}
