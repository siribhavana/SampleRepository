package com.crm.FileUtility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility
{
	public String json(String key) throws Exception
	{
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./ExternalResourcesFiles/Commondataorange.properties"));
		JSONObject map=(JSONObject)obj;
		String data=(String)map.get(key);
		return data;
	}
}
