package com.testing.tests;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Account_Page;
import com.testing.pages.Login_page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class TestSheet_CreateAccount extends BaseTest_Salesforce {
	
	//WebDriver driver;
		Login_page login;
		PropertiesFile property;
		ScreenshotUtility screenshot;
		Usermenu_page usermenu;
		Account_Page createaccount;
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
			
		}
		
		@Test(groups = {"smoke","regression"})
		public void tc10_CreateAccount()
		{
			
			String username = property.getproperty("username");
			login.enterUsername(username);
			login.clickLogin();
			String password = property.getproperty("password");
			login.enterPassword(password);
			login.clickLogin();
			
			createaccount.clickaccounts();
			createaccount.newaccountname();
			String newaccountname = property.getproperty("Accountname");

			String accountname  = createaccount.Enteraccountname(newaccountname);
			createaccount.type("Technology Partner");
			createaccount.prioritydropdown("High");
			createaccount.save();
			String Displayedaccountname = createaccount.pageDescription();
			Assert.assertEquals(accountname, Displayedaccountname);
			
			
		}
		
		@Test(groups = {"smoke","regression"})
		public void tc11_CreateNewView()
		{
			
			String username = property.getproperty("username");
			login.enterUsername(username);
			login.clickLogin();
			String password = property.getproperty("password");
			login.enterPassword(password);
			login.clickLogin();
			createaccount.clickaccounts();
			createaccount.newview();
			viewnameentered = createaccount.viewname("Firstviewaccount");
			createaccount.viewuniquename("Firstviewaccountunique" );
			createaccount.saveview();
			boolean ispresent = createaccount.viewdropdownlist(viewnameentered);
		    Assert.assertTrue(ispresent, "The view '" + viewnameentered + "' was not found in the dropdown list!");
		    System.out.println("Test Passed: View is present in the dropdown.");
					
			
		}
		
		@Test(groups = {"regression"},dependsOnMethods = "tc11_CreateNewView")
		public void tc12_EditView()
		{
			String username = property.getproperty("username");
			login.enterUsername(username);
			login.clickLogin();
			String password = property.getproperty("password");
			login.enterPassword(password);
			login.clickLogin();
			createaccount.clickaccounts();
			//get  the viewaccount from top
			createaccount.viewdropdowm(viewnameentered);
			createaccount.edit();
			String editedviewname = createaccount.editviewname(viewnameentered);
			createaccount.additionafieldlist("Phone");
			createaccount.operatorlist("equals");
			createaccount.operatortext("operatorvalue");
			createaccount.availablefieldsdrodown("Last Activity");
			createaccount.rightArrowIconclick();
			createaccount.saveview();
			String displayedview = createaccount.viewlist();
		    Assert.assertEquals(displayedview, editedviewname, "The displayed value is incorrect");
		    System.out.println("The displayed value is correct" +displayedview);
		    Assert.assertTrue(createaccount.lastactivitydisplayed(),"The Last Activity column is not displayed");
		
			
			
		}
		
		@Test(groups = {"regression"})
		public void tc13_MergeAccounts()
		{
			String username = property.getproperty("username");
			login.enterUsername(username);
			login.clickLogin();
			String password = property.getproperty("password");
			login.enterPassword(password);
			login.clickLogin();
			createaccount.clickaccounts();
			createaccount.mergeaccounts();
			createaccount.enterfindaccounts("selenium");
			createaccount.findaccountclick();
			createaccount.checktwodatarows();
			createaccount.clicknext();
			createaccount.clickmerge();
			createaccount.clickaccounts();
			String Mergedavccountname = createaccount.Accountnamedisplay();
			boolean iscontains = Mergedavccountname.contains("selenium");
		      
		    Assert.assertTrue(iscontains, "The merged account name does not contain selenium");
		   System.out.println("Merged Account name contains selenium");
		   
		}
		
		@Test(groups = {"regression"})
		public void tc14_CreateAccountReport()
		{
			String username = property.getproperty("username");
			login.enterUsername(username);
			login.clickLogin();
			String password = property.getproperty("password");
			login.enterPassword(password);
			login.clickLogin();
			createaccount.clickaccounts();
			createaccount.clicklastactivityaccount();
			createaccount.clickdateColumn();
			createaccount.datefieldlist();
			createaccount.enterstartDate();
			createaccount.enterendDate();
			createaccount.savebutton();
			createaccount.enterreportname("Seleniumname");
			createaccount.clearreportuniquename();
			createaccount.enterreportdevname("Seleniumuniuename22uniwq");
			createaccount.clicksavereport();
			//createaccount.clickrunreport();
			
		}
		
		@AfterMethod(alwaysRun=true)
		public void teardown()
		{
			closesalesforceappbrowser();
		}
		
		   	  		
		

}
