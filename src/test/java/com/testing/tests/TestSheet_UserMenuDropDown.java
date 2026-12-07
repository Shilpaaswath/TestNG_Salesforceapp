package com.testing.tests;

import java.io.File;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Contacts_Page;
import com.testing.pages.Login_page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;


public class TestSheet_UserMenuDropDown extends BaseTest_Salesforce {
	
	//WebDriver driver;
	Login_page login;
	PropertiesFile property;
	ScreenshotUtility screenshot;
	Usermenu_page usermenu;
	Contacts_Page contact;
	@BeforeMethod(alwaysRun = true)
	public void test_Launchsalesforcebrowser()
	{
		driver =opensalesforceappbrowser();
		//driver = nooptions_opensalesforceappbrowser();
		login = new Login_page(driver);
		usermenu = new Usermenu_page(driver);
		property = new PropertiesFile();
		screenshot = new ScreenshotUtility();
	    contact = new Contacts_Page(driver);
		
	}
	
	
	@Test(groups = {"smoke","regression"})
	public void tc05_SelectUsermenu()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
	
		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		String usernamedisplay =login.userdisplayed();
		Assert.assertTrue(usernamedisplay.contains("Shilpa"));
		usermenu.usernavarrow();
		List<String> actualmenuitems = usermenu.getmenuitemslist();
        
        List<String> ExpectedMenuItems = List.of("My Profile","My Settings","Developer Console","Switch to Lightning Experience","Logout");
        
		for(String expected : ExpectedMenuItems)
		{
			Assert.assertTrue(actualmenuitems.contains(expected), "X Autamation failure :missing  expected dropdown option");
		}
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
		
	 }
	
	
	@Test(groups = {"regression"})
	public void tc06_selectmyprofileoption()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		login.clearPassword();
		String password = property.getproperty("password");
		
		login.enterPassword(password);
		login.clickLogin();
	
		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		usermenu.userlable();
		usermenu.myprofile();
		usermenu.editprofile();
		usermenu.aboutTab();
		usermenu.clearlastname();
		usermenu.lastname();
		usermenu.saveall();
		usermenu.publisherattachtext();
		usermenu.posttext("Post salesforce");
		usermenu.publishersharebutton();
		String postvaluetext = usermenu.postvaluetext();
		Assert.assertEquals(postvaluetext, "Post salesforce" , "X not diaplyed correct post");
		
		usermenu.file();
		usermenu.chatterUploadFileAction();
		String filepath = System.getProperty("user.dir") 
		        + File.separator + "src" 
		        + File.separator + "test" 
		        + File.separator + "resources" 
		        + File.separator + "testdata" 
		        + File.separator + "Salesforcetext1.txt";
		usermenu.chatterFile(filepath);
		usermenu.publishersharebutton();
		//Assert.assertTrue(usermenu.imgcreatepreviewdisplayed(),"Image of File Exists");
		usermenu.file();
		//usermenu.moreactions();
		//usermenu.clickviewfiledetails();
	
		
		//String filename =usermenu.filetitle();
		//System.out.println("The uploaded filename is " +filename);
		//usermenu.movetosalesforcetextcopy();
		//contact.clickhome();
		//usermenu.moreactions();
		//usermenu.clickviewfiledetails();
		//usermenu.clicksalesforcetextcopy();
		//String pagedetails=usermenu.previewpagedetail();
		//System.out.println("The preview page has " +pagedetails);
		//usermenu.close();
		usermenu.userlable();
		usermenu.myprofile();
		usermenu.movetomoderator();
		usermenu.addphoto();
		String photopath = System.getProperty("user.dir") 
		        + File.separator + "src" 
		        + File.separator + "test" 
		        + File.separator + "resources" 
		        + File.separator + "testdata" 
		        + File.separator + "photo.png";
	    usermenu.uploadphoto(photopath);
	    usermenu.submitphoto();
	    
	    usermenu.movetomupdatedoderator();
	    usermenu.deletephoto();
	    usermenu.clickokdeletephoto();
	    System.out.println("The photo is deleted");
	    
	    
	    String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
		//usermenu.userlable();
		//usermenu.myprofile();
		//usermenu.clickdelete();
		//usermenu.iframeOK();
		
		
	}
	
	@Test(groups = {"regression", "risk"})
	public void tc07_SelectMySettingsOptions()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		login.clearPassword();
		String password = property.getproperty("password");
		
		login.enterPassword(password);
		login.clickLogin();
	
		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		usermenu.usernavarrow();
		usermenu.mysettings();
		usermenu.personalinfo();
		usermenu.loginhistory();
		usermenu.downloadloginhistory();
		
		String downloadfolder = System.getProperty("user.home")+File.separator+"Downloads";

		File folder = new File(downloadfolder);
		File[] files = folder.listFiles();
		for (File file : files)
		{
			if(file.getName().endsWith(".csv")&& file.getName().contains("LoginHistory"))
			{
				System.out.println("Downloaded CSV file is : " +file.getName());
			}
		}
		
		usermenu.displayAndLayoutfont();
		usermenu.customizeTabsfont();
		usermenu.customapp();
		usermenu.availabletabs();
		usermenu.rightArrowIcon();
		usermenu.selectedtabs();
		usermenu.save();
		
		//Email
		
		usermenu.emailclick();
		usermenu.emailsettingsfont();
		usermenu.sendername();
		usermenu.senderemail();
		usermenu.autobcc1();
		usermenu.save();
		usermenu.alertwindow();
		String emailsavedmessage = usermenu.savedmessage();
		Assert.assertEquals(emailsavedmessage, "Your settings have been successfully saved.");
		
		usermenu.calendarAndRemindersfont();
		usermenu.remindersfont();
		String parentwindow =usermenu.parentgetwindowhandle();
		System.out.println(parentwindow);
		
		usermenu.testbtn();
		Set<String> windows = usermenu.childgetwindowhandles();
		for(String window : windows)
		{
			System.out.println(window);
			if(!window.equals(parentwindow))
			{
				System.out.println("I am inside if loop");
				usermenu.switchtowindow(window);
				String sampleevent = usermenu.sampleventtext();
				Assert.assertTrue(sampleevent.contains("Sample Event."));
				System.out.println("sampleevent text is : " +sampleevent);
				if(sampleevent.contains("Sample Event"))
				{
					System.out.println("Sample event pop window is dispayed.");
				}
				//driver.close();

						
			}
		}
		
		usermenu.usernavarrow();
		usermenu.mysettings();
		usermenu.displayAndLayoutfont();
		usermenu.customizeTabsfont();
		usermenu.customapp();
		usermenu.selectedtabs();
		usermenu.leftArrowIcon();
		usermenu.save();
		
			
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	}
	@Test(groups = {"smoke","regression"})
	public void tc08_DevelopersConsole()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		login.clearPassword();
		String password = property.getproperty("password");
		
		login.enterPassword(password);
		login.clickLogin();

		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		String parentwindow =usermenu.parentgetwindowhandle();
		usermenu.usernavarrow();
		usermenu.developerconsole();
		Set<String> windows = usermenu.childgetwindowhandles();
		for(String window : windows)
		{
			if(!window.equals(parentwindow))
			{
				
				WebDriver childwindow = usermenu.switchtowindow(window);
				childwindow.close();
			}
			
		}
		
		usermenu.switchtowindow(parentwindow);
		Set<String> remainingwindows = usermenu.childgetwindowhandles();
		Assert.assertTrue(remainingwindows.size()==1);
		
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	}
	
	@Test(groups = {"smoke", "regression"})
	public void tc09_Logout()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		login.clearPassword();
		String password = property.getproperty("password");
		
		login.enterPassword(password);
		login.clickLogin();
		
		Assert.assertTrue(login.homepage(), "Salesforcehomepage is displayed");
		usermenu.usernavarrow();
		usermenu.logout();
		String actualcurrenturl = usermenu.getcurrenturl();
		
		String Expectedurl = "https://orgfarm-534878b29f-dev-ed.develop.my.salesforce.com/secur/logout.jsp";
		
		Assert.assertEquals(actualcurrenturl, Expectedurl);
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.takescreenshot(driver,methodName);
	}
	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		closesalesforceappbrowser();
	}
	

}
