package Utilities;


import java.io.FileReader;
import java.util.Properties;

import TestBase.BaseClass;

public class ConfigReader extends BaseClass {
	
	private static Properties prop;
	private static final String CONFIG_FILE_PATH=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
	
	static
	{
		try
		{
			FileReader file= new FileReader(CONFIG_FILE_PATH);
			prop=new Properties();
			prop.load(file);
			logger.info("Config file loaded successfully from " + CONFIG_FILE_PATH);
			System.out.println("Config file loaded successfully");
		}
		catch(Exception e)
		{
			logger.info("Failed to load config file: " + CONFIG_FILE_PATH);
			e.printStackTrace();
			throw new RuntimeException("Failed to load config file"+CONFIG_FILE_PATH,e);
		}
	
	}
	public static String getPropertyValue(String key)
	{
		if(prop==null)
		{
			throw new IllegalStateException("File is not loaded properly");
		}
		String value=prop.getProperty(key);
		if(value==null || value.trim().isEmpty())
		{
			throw new IllegalArgumentException("Property key "+key+" is missing or is Empty");
		}
		
		return value;
	}

}
