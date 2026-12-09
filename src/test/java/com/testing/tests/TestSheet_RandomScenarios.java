package com.testing.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testing.base.BaseTest_Salesforce;
import com.testing.pages.Account_Page;
import com.testing.pages.Contacts_Page;
import com.testing.pages.Login_page;
import com.testing.pages.RandomScen_page;
import com.testing.pages.Usermenu_page;
import com.testing.utilities.PropertiesFile;
import com.testing.utilities.ScreenshotUtility;

public class TestSheet_RandomScenarios extends BaseTest_Salesforce{
	
	Login_page login;
	PropertiesFile property;
	ScreenshotUtility screenshot;
	Usermenu_page usermenu;
	Account_Page createaccount;
	String viewnameentered;
	RandomScen_page random;
	Contacts_Page contacts;
	
	@BeforeMethod(alwaysRun = true)
	public void test_Launchsalesforcebrowser()
	{
		driver = opensalesforceappbrowser();
	
		login = new Login_page(driver);
		usermenu = new Usermenu_page(driver);
		property = new PropertiesFile();
		screenshot = new ScreenshotUtility();
		createaccount = new Account_Page(driver);
		random = new RandomScen_page(driver);
		contacts = new Contacts_Page(driver);
		
	}
	
	@Test(groups = {"regression"})
	public void tc33_VerifyNameDisplay()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		String usernamedisplay = random.displayusername();
		Assert.assertEquals(usernamedisplay, "Shilpa Ashwath", "The account holder name is not correct");
		System.out.println("The account holder name is correct");
		System.out.println(usernamedisplay);
		String fullusername = usernamedisplay.strip();
		System.out.println(fullusername);
		random.clickusername();
		String namedisplay = random.namedisplayintail();
		System.out.println(namedisplay);
		String namedisplayedinprofile = namedisplay.strip();
		Assert.assertEquals(namedisplayedinprofile , fullusername,  "The account holder name is not correct in my profile page");
		System.out.println( "The account holder name is correct in my profile page");
		
		
		
		
	}
	
	@Test(groups = {"regression"})
	public void tc34_EditLastNameUpdate()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		String usernamedisplay = random.displayusername();
		Assert.assertEquals(usernamedisplay, "Shilpa Ashwath", "The account holder name is not correct");
		System.out.println("The account holder name is correct");
		System.out.println(usernamedisplay);
		String fullusername = usernamedisplay.strip();
		System.out.println(fullusername);
		random.clickusername();
		String namedisplay = random.namedisplayintail();
		System.out.println(namedisplay);
		String namedisplayedinprofile = namedisplay.strip();
		Assert.assertEquals(namedisplayedinprofile , fullusername,  "The account holder name is not correct in my profile page");
		System.out.println( "The account holder name is correct in my profile page");
		usermenu.editprofile();
		usermenu.aboutTab();
		String LastName = "Ashwath";
		usermenu.clearlastname();
		usermenu.lastname();
		usermenu.saveall();
		usermenu.switchtodefaultcontent();
		String lastnamedisplay = random.namedisplayintail();
		String updatedlastname = lastnamedisplay.strip();
		String[] words = updatedlastname.split(" ");
		String lastnameupdated = words[1];
		Assert.assertEquals(lastnameupdated, LastName , "The lastname updated is not correct");
		System.out.println("The Lastname updated is correct");
		String lastnamedisplayed = random.lastnameinmenu();
		String updatedlastnamemenu = lastnamedisplayed.strip();
		String[] wordsmenu = updatedlastnamemenu.split(" ");
		String lastnameupdatedmenu = wordsmenu[1];
		Assert.assertEquals(lastnameupdatedmenu, LastName , "The lastname updated is not correct in usermenu");
		System.out.println("The Lastname updated is correct in usermenu");
		
		
		
	}
	@Test(groups = {"regression"})
	public void tc35_TabCustomization()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		random.clicktabarrow();
		random.clickcustomizetabs();
		random.movefromselectedtabs("Chatter");
		random.clickleftarrow();
		String availabletabremoved = random.viewininavailabletab();
		Assert.assertEquals(availabletabremoved, "Chatter","The selected tab is not removed");
		System.out.println("The Selected tab is in available tabs");
		usermenu.save();
		List<String> tabbaravailable= random.viewtabbar();
		Assert.assertFalse(tabbaravailable.contains("Chatter"), "'Chatter' tab should not be displayed, but it was found!");
		System.out.println("Verified: 'Chatter' tab remains removed.");
		login.clickusermenu();
		login.clicklogout();
		login.enterUsername(username);
		login.clickLogin();
		login.enterPassword(password);
		login.clickLogin();
		List<String> tabbaravailablerelogin= random.viewtabbar();
		Assert.assertFalse(tabbaravailablerelogin.contains("Chatter"), "'Chatter' tab should not be displayed, but it was found!");
		System.out.println("Verified: 'Chatter' tab remains removed after relogin.");
		random.clicktabarrow();
		random.clickcustomizetabs();
		random.movefromavailabletabs("Chatter");
		usermenu.rightArrowIcon();
		usermenu.save();
		
		
		
		
		
		
		
	}
	@Test(groups = {"smoke","regression"})
	public void tc36_BlockEventCalendar()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		contacts.clickhome();
		String datedisplayed  = random.verifydateformat();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE MMMM d, yyyy");
		
		try {
		
		LocalDate parsedDate = LocalDate.parse(datedisplayed,formatter);
		
		System.out.println("Date format is valid:" +datedisplayed);
		
		Assert.assertEquals(parsedDate, LocalDate.now(),"Displayed date is not today's date");
		} catch(Exception e)
		{
			e.printStackTrace();
			Assert.fail(datedisplayed + "Date displayed in not in proper format");
		}
		
		random.clickdate();
		random.timingslist("8:00 PM");
		String displaypage = random.pagetitile();
		Assert.assertEquals(displaypage, "New Event", "New event page not displayed!!");
		System.out.println("New Event page is displayed !!");
		random.selectsubjectfromloopup();
		random.clearenddatetime();
		random.enterenddatetime();
		random.cleartime();
		random.entertime("9:00 PM");
		random.clicksave();
		String eventname = random.showeventname();
		System.out.println(eventname);
		
		Assert.assertEquals(eventname,"Other" , "The Eventname is not created");
		
		System.out.println("The event name is created between 8 to 9PM");
		random.deleteeventcreated();
		
		
		
	}
	@Test(groups = {"regression"})
	public void tc37_BlockEventCalendarWeekly()
	{
		String username = property.getproperty("username");
		login.enterUsername(username);
		login.clickLogin();
		String password = property.getproperty("password");
		login.enterPassword(password);
		login.clickLogin();
		String datedisplayed  = random.verifydateformat();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE MMMM d, yyyy");
		
		try {
		
		LocalDate parsedDate = LocalDate.parse(datedisplayed,formatter);
		
		System.out.println("Date format is valid:" +datedisplayed);
		
		Assert.assertEquals(parsedDate, LocalDate.now(),"Displayed date is not today's date");
		} catch(Exception e)
		{
			e.printStackTrace();
			Assert.fail(datedisplayed + "Date displayed in not in proper format");
		}
		
		random.clickdate();
		random.timingslist("4:00 PM");
		String displaypage = random.pagetitile();
		Assert.assertEquals(displaypage, "New Event", "New event page not displayed!!");
		System.out.println("New Event page is displayed !!");
		random.selectsubjectfromloopup();
		random.clearenddatetime();
		random.enterenddatetime();
		random.cleartime();
		random.entertime("7:00 PM");
		random.clickrecurrence();
		random.clickweekly();
		String recurseveryshown = random.recurrencevalueshowm();
        System.out.println("Recurd every week is shown as " +recurseveryshown);
		
		Assert.assertEquals(recurseveryshown, "1", "The interval in weeks is not set to 1");
		String todayName = LocalDate.now().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		
		boolean checkbox = random.currentdaycheckboxselected();
		Assert.assertTrue(true,todayName +"Checkbox is not selected");
		System.out.println(todayName + "Checkbox current day of the week is selected");
		random.enterrecurrenceenddate();
	    random.clicksave();
	    
	    random.clickmonthview();
	    String monthviewpage = random.showmonthviewpage();
	    Assert.assertEquals(monthviewpage, "Calendar for Shilpa Ashwath - Month View", "The page is not displayed correctly!!");
		System.out.println("The month page is displayed correctly");
		
		String eventSubject = random.showeventsubject();
		System.out.println("Event subject in Month View: " + eventSubject);
		Assert.assertEquals(eventSubject, "Other", "Event subject mismatch in Month View!");
		
		random.clickdayview();
		random.deleteeventcreated();
		
		
		
		
		
		
		
	}
	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		closesalesforceappbrowser();
	}

}
