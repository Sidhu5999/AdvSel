package com.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JSONUtility {
	
	public String getDatafromJsonfile(String key) throws FileNotFoundException, IOException, ParseException {
		
		// Step 1: Read data from JSon file 
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./ConfigAppData/cdata.json"));
		
		// Step 2: Change the Java Object into JSON file -- Down Casting 
		JSONObject  jobj=(JSONObject)obj;	
		String data=(String) jobj.get(key);
		return data;
	}
}
