package com.crm.FileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	public String fileUtilityproperties(String key) throws Exception
	{
		FileInputStream fis=new FileInputStream("./ExternalResourcesFiles/Commondataorange.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String data=System.getProperty(key);
		return data;
	}
}
