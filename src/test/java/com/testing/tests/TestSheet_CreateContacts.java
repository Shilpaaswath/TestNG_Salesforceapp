package com.testing.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Account_Page;
import com.testing.pages.Contacts_Page;
import com.testing.pages.Login_page;
import com.testing.pages.Oppurtunity_Page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class TestSheet_CreateContacts extends BaseTest_Salesforce {
	
	Login_page login;
	PropertiesFile property;
	ScreenshotUtility screenshot;
	Usermenu_page usermenu;
	Account_Page createaccount;
	String viewnameentered;
	Contacts_Page contacts;
	Oppurtunity_Page opportunity;
	
	
	@BeforeMethod(alwaysRun = true)
	public void test_Launchsalesforcebrowser()
	{
		driver = opensalesforceappbrowser();
	
		login = new Login_page(driver);
		usermenu = new Usermenu_page(driver);
		property = new PropertiesFile();
		screenshot = new ScreenshotUtility();
		createaccount = new Account_Page(driver);
		contacts = new Contacts_Page(driver);
		opportunity = new Oppurtunity_Page(driver);
		
	}
	
	@Test(groups = {"smoke","regression"})
	public void tc25_CreateNewContact()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickcontacts();
		contacts.clicknewbutton();
		
		String contactentered = contacts.enterlastname("New contact");
		opportunity.selectaccountnamefromloopup();
		contacts.savecontact();
		String contactpage = contacts.showcontactpagename();
		Assert.assertEquals( contactpage, contactentered, "The Displayed page is not correct");
		System.out.println("New contactpage is displayed");
		
		
		
	}
	
	@Test(groups = {"regression"})
	public void tc26__Newviewincontacts()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickcontacts();
		createaccount.newview();
		viewnameentered = createaccount.viewname("Firstviewaccount");
		createaccount.viewuniquename("Firstviewaccountunique" );
		createaccount.saveview();
		boolean ispresent = createaccount.viewdropdownlist(viewnameentered);
	    Assert.assertTrue(ispresent, "The view '" + viewnameentered + "' was not found in the dropdown list!");
	    System.out.println("Test Passed: View is present in the dropdown.");
				
		
		
	
	}
	
	@Test(groups = {"regression"})
	public void tc27__Recentlycreatedcontact()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickcontacts();
		contacts.selectrecentlycreated("Recently Created");
		int rowcount =contacts.countrowcount();
		System.out.println("Number of Recently created contacts " +rowcount);
		
	}
	
	@Test(groups = {"regression"})
	public void tc28__MyContacts()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickcontacts();
		contacts.selectmycontacts("My Contacts");
		String selectedcontact = contacts.contactselected();
		
		
		Assert.assertEquals(selectedcontact, "My Contacts", "The selected is not My contacts");
		System.out.println("The page displayed is mycontacts page");
		
	}
	
	@Test(groups = {"regression"})
	public void tc29__Contactsincontactpage()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickcontacts();
		contacts.clicknewcontact();
		String Leadpage = contacts.showcontactpagename();
		Assert.assertEquals( Leadpage, "New Contact", "The Displayed page is not correct");
		System.out.println("New Contact page is displayed");
		
	}
	
	@Test(groups = {"regression"})
	public void tc30__Errormessageinviewpage()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		contacts.clicnewinhome();
		contacts.clickcontactfrommenu();
		String newcontactpage =contacts.showcontactpagename();
		Assert.assertEquals( newcontactpage, "New Contact", "The Displayed page is not correct");
		System.out.println("New Contact page is displayed");
		contacts.clickcontacts();
		createaccount.newview();
		createaccount.viewuniquename("Firstviewaccountunique" );
		createaccount.saveview();
		String errormessage = contacts.showerrormessage();
	    System.out.println("The error messgae displayed is " +errormessage);
		
		
	}
	
	@Test(groups = {"regression"})
	public void tc31_Cancelnewview()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		contacts.clicnewinhome();
		contacts.clickcontactfrommenu();
		String newcontactpage =contacts.showcontactpagename();
		Assert.assertEquals( newcontactpage, "New Contact", "The Displayed page is not correct");
		System.out.println("New Contact page is displayed");
		contacts.clickcontacts();
		createaccount.newview();
		viewnameentered = createaccount.viewname("Firstviewaccount");
		createaccount.viewuniquename("Firstviewaccountunique" );
		contacts.clickcancel();
		boolean isnotcreated = contacts.viewverifyviewnamenotcreated(viewnameentered);
		
		Assert.assertEquals(isnotcreated, false , "The viewname is created");
		System.out.println("The viewname is not created");
	
		
	}
	
	@Test(groups = {"regression"})
	public void tc32_ContactSaveandNew()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		contacts.clicnewinhome();
		contacts.clickcontactfrommenu();
		
		
		contacts.clickcontacts();
		contacts.clicknewbutton();
		
		String contactentered = contacts.enterlastname("New contact");
		opportunity.selectaccountnamefromloopup();
		
		
		contacts.clicksavenew();
		String contactpage = contacts.showcontactpagename();
		Assert.assertEquals( contactpage, "New Contact", "The Displayed page is not correct");
		System.out.println("New contactpage is displayed");
		String contactcreated = contacts.verifycontactcreated();
		Assert.assertEquals( contactcreated, contactentered, "The Displayed page is not correct");
		System.out.println("New contact is created");
	
	}
	
	
	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		closesalesforceappbrowser();
	}
	

}
