package com.testing.tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Account_Page;
import com.testing.pages.Leads_Page;
import com.testing.pages.Login_page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class TestSheet_Leads extends BaseTest_Salesforce {
	
	//WebDriver driver;
			Login_page login;
			PropertiesFile property;
			ScreenshotUtility screenshot;
			Usermenu_page usermenu;
			Account_Page createaccount;
			Leads_Page leadpage;
			String viewnameentered;
			
			@BeforeMethod(alwaysRun = true)
			public void test_Launchsalesforcebrowser()
			{
				driver = opensalesforceappbrowser();
			
				login = new Login_page(driver);
				usermenu = new Usermenu_page(driver);
				property = new PropertiesFile();
				screenshot = new ScreenshotUtility();
				createaccount = new Account_Page(driver);
				leadpage = new Leads_Page(driver);
				
			}
			
			@Test(groups = {"smoke","regression","leads"})
			public void tc20_LeadsTab()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				String Displayedpage = leadpage.displaypagetype();
				Assert.assertEquals( Displayedpage, "Leads", "The Displayed page is not correct");
				System.out.println("The Displayed Page is LeadsHome page is correct");
				
			}
			
			@Test(groups = {"regression","leads"})
			public void tc21_LeadsSelectView()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				String Displayedpage = leadpage.displaypagetype();
				Assert.assertEquals( Displayedpage, "Leads", "The Displayed page is not correct");
				System.out.println("The Displayed Page is LeadsHome page is correct");
				List<String> actualviewleadslist = leadpage.verifyleadsdropdown();
				List<String> expectedviewleadslist = Arrays.asList("All Open Leads","My Unread Leads","Recently Viewed Leads","Today's Leads","View - Custom 1","View - Custom 2");
				Assert.assertEquals( actualviewleadslist, expectedviewleadslist, "The Leads dropdown is not as expected");
				System.out.println("The dropdown list is as Expected");
				
				
				
			}
			
			@Test(groups = {"regression","leads"})
			public void tc22_DefaultView()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				String Displayedpage = leadpage.displaypagetype();
				Assert.assertEquals( Displayedpage, "Leads", "The Displayed page is not correct");
				System.out.println("The Displayed Page is LeadsHome page is correct");
				leadpage.selectleads("Today's Leads");
				login.clickusermenu();
				login.clicklogout();
				login.enterUsername(username);
				login.clickLogin();
				
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				leadpage.clickgo();
				String Leadselected = leadpage.verifyselectedleadoption();
				Assert.assertEquals( Leadselected, "Today's Leads", "The dropdown selected  is not correct");
				System.out.println("The dropdown selected is correct");
						
				
			}
			
			@Test(groups = {"regression","leads"})
			public void tc23_TodaysLeadWork()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				String Displayedpage = leadpage.displaypagetype();
				Assert.assertEquals( Displayedpage, "Leads", "The Displayed page is not correct");
				System.out.println("The Displayed Page is LeadsHome page is correct");
				leadpage.selectleads("Today's Leads");
				leadpage.clickgo();
				String Leadselected = leadpage.verifyselectedleadoption();
				Assert.assertEquals( Leadselected, "Today's Leads", "The dropdown selected  is not correct");
				System.out.println("The dropdown selected is correct");
				
			}
			
			@Test(groups = {"regression","leads"})
			public void tc24_LeadsNewbutton()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				leadpage.clickleads();
				leadpage.clicknew();
				String Leadpage = leadpage.getdisplaypage();
				Assert.assertEquals( Leadpage, "New Lead", "The Displayed page is not correct");
				System.out.println("New Leadpage is displayed");
				leadpage.enterlastname("LeadLastName");
				leadpage.entercompanyname("Leadcompanyname");
				leadpage.clicksave();
				String NewLeadpage =  leadpage.getpagename();
				Assert.assertEquals( NewLeadpage, "LeadLastName", "The Displayed page is not correct");
				System.out.println("New Leadpage created  is displayed");			
				
			}
			
			
			
			
			
			@AfterMethod(alwaysRun=true)
			public void teardown()
			{
				closesalesforceappbrowser();
			}
			
			
			

}
