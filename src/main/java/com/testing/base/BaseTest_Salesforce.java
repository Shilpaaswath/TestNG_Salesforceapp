package com.testing.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import com.testing.utilities.PropertiesFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest_Salesforce {
	
    protected WebDriver driver;
    PropertiesFile property = new PropertiesFile();
	
	public WebDriver opensalesforceappbrowser()
	{
		if(driver==null)
		{
			
			String browser = System.getProperty("browser", "chrome");
			
			if (browser.equalsIgnoreCase("edge")) {
                EdgeOptions edgeOptions = new EdgeOptions();
                //WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver(edgeOptions);
            } else {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--user-data-dir=C:\\SalesforceAutomationnew\\ChromeProfile");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(options);
            }

            driver.manage().deleteAllCookies();

            String applicationurl = property.getproperty("url");
            driver.get(applicationurl);
            driver.manage().window().maximize();
			
			
			
			
			
			
			//old code 
			
	/*	ChromeOptions options = new ChromeOptions();

		options.addArguments(
		    "--user-data-dir=C:\\SalesforceAutomationnew\\ChromeProfile");

		WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		
		String applicationurl = property.getproperty("url");
		
		driver.get(applicationurl);
		driver.manage().window().maximize();*/
		
		}
		
		return driver;
		
	}

	
	
	
	public void closesalesforceappbrowser()
	{
		if (driver!=null)
		{
		//driver.close();
		driver.quit();
		driver=null;
		}
	}

	public WebDriver getDriver() {
	    return driver;
	}
}
