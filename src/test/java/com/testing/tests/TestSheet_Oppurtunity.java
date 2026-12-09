package com.testing.tests;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Account_Page;
import com.testing.pages.Login_page;
import com.testing.pages.Oppurtunity_Page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class TestSheet_Oppurtunity extends BaseTest_Salesforce {
	
	//WebDriver driver;
			Login_page login;
			PropertiesFile property;
			ScreenshotUtility screenshot;
			Oppurtunity_Page opportunity;
			
			
			@BeforeMethod(alwaysRun = true)
			public void test_Launchsalesforcebrowser()
			{
				driver = opensalesforceappbrowser();
			
				login = new Login_page(driver);
			
				property = new PropertiesFile();
				screenshot = new ScreenshotUtility();
				opportunity = new Oppurtunity_Page(driver);
				
			}
			
			@Test(groups = {"regression"})
			
			public void tc15_oppurtunitiesdropdown()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				opportunity.clickoppurtunity();
				List<WebElement> optionspresent = opportunity.opportunitespresent();
				List<String> actualoptions = new ArrayList<>();
				for(WebElement options : optionspresent )
				{
					actualoptions.add(options.getText().trim());
				}
				
				List<String> expectedoptions = new ArrayList<>();
				expectedoptions.add("All Opportunities");
				expectedoptions.add("Closing Next Month");
				expectedoptions.add("Closing This Month");
				expectedoptions.add("My Opportunities");
				expectedoptions.add("New Last Week");
				expectedoptions.add("New This Week");
				expectedoptions.add("Opportunity Pipeline");
				expectedoptions.add("Private");
				expectedoptions.add("Recently Viewed Opportunities");
				expectedoptions.add("Won");
				Assert.assertEquals(actualoptions,expectedoptions , "dropdown options does not match!!");
				System.out.println("dropdown options match!!");
				
			}
			
			@Test(groups = {"smoke","regression"})
			public void tc16_CreatenewOpty()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				opportunity.clickoppurtunity();
				opportunity.clicknewopportunity();
				String enteropportunityname = "Newopputunity";
				String opportunitynameentered = opportunity.enteropportunityname(enteropportunityname);
				opportunity.selectaccountnamefromloopup();
				opportunity.enterdate();
				opportunity.selectprobability("Prospecting");
				opportunity.clicksave();
				String addedoppurtunity = opportunity.checkopportunityadded();
				Assert.assertEquals(addedoppurtunity,opportunitynameentered, "The oppurtunity name is different");
				System.out.println("The Oppurtunity name is same");
				
				
				
			}
			
			@Test(groups = {"regression"})
			
			public void tc17_Opportunitypipelinereport()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				opportunity.clickoppurtunity();
				opportunity.clickopportunitypipeline();
				String displayedpage =opportunity.getdisplaypagetext();
				Assert.assertEquals( displayedpage, "Opportunity Pipeline", "The Displayed page is not correct");
				System.out.println("The Displayed Page is correct"); 
				List<String> opportunitiespipelined = opportunity.viewapportunitiespipelined();
				int count = opportunitiespipelined.size();
				System.out.println("The OppurtunityName displayed in pipeline is " +opportunitiespipelined);
				System.out.println("The number of items in pipeline is " +count);
						
				
			}
			
			
		    @Test(groups = {"regression"})
			
			public void tc18_TestStuckOpportunitiesReport()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				opportunity.clickoppurtunity();
				opportunity.clickstuckopportunity();
				String displayedpage =opportunity.getdisplaypagetext();
				Assert.assertEquals( displayedpage, "Stuck Opportunities", "The Displayed page is not correct");
				System.out.println("The Displayed Page is correct"); 
				List<String> stuckopportunitiespipelined = opportunity.viewstuckopportunitypipelined();
				int count = stuckopportunitiespipelined.size();
				System.out.println("The OppurtunityName displayed in pipeline is " +stuckopportunitiespipelined);
				System.out.println("The number of items in pipeline is " +count);
						
				
			}
		    
		    @Test(groups = {"regression"})
			public void tc19_Testquarterlysummaryreport()
			{
				String username = property.getproperty("username");
				login.enterUsername(username);
				login.clickLogin();
				String password = property.getproperty("password");
				login.enterPassword(password);
				login.clickLogin();
				opportunity.clickoppurtunity();
				opportunity.selectquarterlyinterval("Current FY");
				opportunity.selectquarterlyinclude("Open Opportunities");
				opportunity.runreport();
				
				String displayedpage =opportunity.getdisplaypagetext();
				Assert.assertEquals( displayedpage, "Opportunity Report", "The Displayed page is not correct");
				System.out.println("The Displayed Page is correct"); 
				List<String> opportunitiesReport = opportunity.viewquartersummartreport();
				int count = opportunitiesReport.size();
				System.out.println("The OppurtunityName displayed in pipeline is " +opportunitiesReport);
				System.out.println("The number of items in pipeline is " +count);
						
				
			}
		    
			@AfterMethod(alwaysRun=true)
			public void teardown()
			{
				closesalesforceappbrowser();
			}
			

}
