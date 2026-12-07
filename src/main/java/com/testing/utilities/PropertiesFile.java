package com.testing.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {

	FileInputStream fileinput;
	Properties prop;
	public String getproperty(String key)
	{
		//create filepath
		String filepath = "properties\\application.properties";
		
		
		//createfileinputstream class
		try {
			fileinput = new FileInputStream(filepath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//properties file object , create a properties class
		
	    prop = new Properties();
	    try {
			prop.load(fileinput);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    
	 // 4.read the value by passing key to prop.get
	    
	    String value = (String )prop.get(key);
	    return value;
	  
		
				
	}
}
