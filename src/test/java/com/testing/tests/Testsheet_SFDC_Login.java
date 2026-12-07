package com.testing.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Login_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class Testsheet_SFDC_Login extends BaseTest_Salesforce {
	
	WebDriver driver;
	Login_page login;
	PropertiesFile property;
	ScreenshotUtility screenshot;
	@BeforeMethod(alwaysRun = true)
	public void test_Launchsalesforcebrowser()
	{
		driver =opensalesforceappbrowser();
		//driver = nooptions_opensalesforceappbrowser();
		login = new Login_page(driver);
		property = new PropertiesFile();
		screenshot = new ScreenshotUtility();
		
	}
	
	@Test(groups = {"regression"})
	public void tc1_login_error_message_1()
	{
		String username = property.getproperty("username");
	
	
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clearPassword();
		login.clickLogin();
		String errormessage = login.getErrormessage();
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
		Assert.assertEquals(errormessage, "Error: Please enter your password.");
		
	}  
	
	@Test(groups = {"smoke","regression"})
	public void tc2_Login_To_SalesForce_2()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		//login.clickLogin();
		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	
	}  
	
  /* @Test(dependsOnGroups = {"regression"},alwaysRun =true)
	public void tc3_Check_RemeberMe_3()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.checkrememberme();
		login.clickLogin();
		login.clickusermenu();
		login.clicklogout();
	    String usernamedisplayed = login.gettextusernameidcard();
	    Assert.assertEquals(username, usernamedisplayed);
	    Boolean checked = login.remembermechecked();
	    Assert.assertEquals(true, checked);
	    login.checkrememberme();
	    String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	    
		
	}*/
	
	@Test(groups = {"regression"})
	public void tc4A_Forgot_Password_4A()
	{
		String username = property.getproperty("username");
		login.clickforgotpassword();
		login.enterforgotemail();
		login.clickcontinue();
		String messageString= login.sendtextmessage();
		
		Assert.assertEquals(messageString, "We’ve sent you an email with a link to finish resetting your password.", "The message sent is wrong");
		System.out.println("The message sent is coprrect");
		
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	
		
		
		
	}
	
	
	@Test(groups = {"regression"})
	public void tc4B_Forgot_Password_4B()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		login.enterPassword("12345");
		login.clickLogin();
		String errormessage = login.getErrormessage();
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
		Assert.assertEquals(errormessage, "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.");
		
		
		
	}
	
	
	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		closesalesforceappbrowser();
	}
	
	
	
	

}
