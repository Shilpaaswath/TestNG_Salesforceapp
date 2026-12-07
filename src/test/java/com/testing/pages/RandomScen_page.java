package com.testing.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.testing.base.BasePage_Salesforce;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RandomScen_page extends BasePage_Salesforce {
	
	
	//WebDriver driver;
	public RandomScen_page(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath="//h1[@class='currentStatusUserName']/a")
	WebElement username;
	
	@FindBy(xpath="//span[contains(@class,'tailNode')]")
	WebElement seenusername;
	
	@FindBy(xpath="//span[contains(@class,'menuButtonLabel')]")
	WebElement lastnameusermenu;
	
	@FindBy(xpath="//img[@class='allTabsArrow']")
	WebElement tabarrow;
	
	@FindBy(xpath="(//input[@title='Customize My Tabs'])")
	WebElement customizetabs;
	
	@FindBy(className ="leftArrowIcon" )
	WebElement leftarrow;
	
	@FindBy(xpath="(//select[@multiple='multiple'])[2]")
	WebElement selectedtabs;
	
	@FindBy(xpath="(//select[@multiple='multiple'])[1]")
	WebElement availabletabs;
	
	
	
	@FindBy(xpath="//ul[@id='tabBar']/li/a")
	List<WebElement> tabbar;
	
	
	@FindBy(xpath="//span[@class='pageDescription']/a")
	WebElement datedisplayed;
	
	@FindBy(xpath="//td[@class='fixedTable']/div[a]")
	List<WebElement> alldaytimingslist;
	
	By specifictime = By.xpath("./a");
	
	@FindBy(xpath = "//h2[@class='pageDescription']")
	WebElement displaypage;
	
	@FindBy(linkText = "Other")
	WebElement clicksubject;
	
	
	
	@FindBy(className ="comboboxIcon" )
	WebElement comboboxlookup;
	
	
	@FindBy(id="EndDateTime")
	WebElement enddatetime;
	
	@FindBy(id="EndDateTime_time")
	WebElement timeenddate;
	
	@FindBy(name = "save")
	WebElement save;
	
	@FindBy(xpath="//div[contains(@class,'multiLineEventBlock')]/span/a")
	WebElement eventname;
	
	@FindBy(xpath="//div[contains(@class,'multiLineEventBlock')]/span/a")
	WebElement eventblocked;
	
	@FindBy(name="delete")
	WebElement delete;
	
	@FindBy(id = "IsRecurrence")
	WebElement recurrence;
	
	@FindBy(xpath="//label[text()='Weekly']")
	WebElement Weekly;
	
	@FindBy(id ="wi")
	WebElement recursevery;
	
	@FindBy(id ="RecurrenceEndDateOnly" )
	WebElement recurrenceenddate;
	
	@FindBy(xpath = "//img[@title='Month View']")
	WebElement monthview;
	
	@FindBy(xpath = "//h1[@class='pageType']")
	WebElement monthpageview;
	
	@FindBy(xpath = "//div[contains(@onmouseover,'ActivityHover')]/a")
	WebElement eventSubject;
	
	@FindBy(xpath = "//img[@title='Day View']")
	WebElement dayview;
	
	
	
	public void clickdayview()
	{
		dayview.click();
	}
	
	
	
	public String showeventsubject()
	{
		String eventSubjectreceived = eventSubject.getText().strip();
		return eventSubjectreceived;
	}
	
	public String showmonthviewpage()
	{
		String monthviewpage = monthpageview.getText();
		return monthviewpage;
	}
	
	public void clickmonthview()
	{
		monthview.click();
	}
	
	public void enterrecurrenceenddate()
	
	{
		DateTimeFormatter enddateformatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String EnddateWEEKLY = LocalDate.now().plusWeeks(5).format(enddateformatter);
		recurrenceenddate.sendKeys(EnddateWEEKLY);
	}
	

	public boolean currentdaycheckboxselected()
	{
		String todayName = LocalDate.now().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		
		By checkboxlocator = By.xpath("//label[text()='" + todayName + "']/preceding-sibling::input[1]");
		
		WebElement checkbox = driver.findElement(checkboxlocator);
		
		return checkbox.isSelected();
	}
	
	
	public String recurrencevalueshowm()
	{
		String recurseveryshown = recursevery.getAttribute("value").trim();
		return recurseveryshown;
	}
	
	public void clickweekly()
	{
		Weekly.click();
	}
	
	public void clickrecurrence()
	{
		recurrence.click();
	}
	
	
	
	
	
	
	public void deleteeventcreated()
	{
		actionmovetoelement(eventblocked);
		waitforelement(delete,40);
		delete.click();
		alertaccept();
		
	}
	
	public String showeventname()
	{
		String eventnameshown  = eventname.getText().strip();
		return eventnameshown;
	}
	
	public void clicksave()
	{
		save.click();
	}
	
	
	
	public void entertime(String endtime)
	{
		timeenddate.sendKeys(endtime);
	}
	
	public void cleartime()
	{
		timeenddate.clear();
	}
	
	public void enterenddatetime()
	{
		DateTimeFormatter enddateformatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String Enddate = LocalDate.now().format(enddateformatter);
		enddatetime.sendKeys(Enddate);
	}
	
	public void clearenddatetime()
	{
		enddatetime.clear();
	}
	
	public void selectsubjectfromloopup()
	{
		
		String parentwindow = parentwindowhandle();
		
		comboboxlookup.click();
		Set<String> childwindows = childwindowhandles();
		for (String window : childwindows)
		{
			if(!window.equals(parentwindow))
			{
				switchtochildwindow(window);
				clicksubject.click();
				switchtoparentwindow(parentwindow);
			}
		}
	}
	
	
	public String pagetitile()
	{
		String pagedisplay = displaypage.getText();
		return pagedisplay;
	}
	
	public void timingslist(String starttime)
	{
		for(WebElement timeing : alldaytimingslist)
		{
			//System.out.println(timeing);
			WebElement pickspecifictime = timeing.findElement(specifictime);
			//System.out.println(specifictime.getText());
			if(pickspecifictime.getText().strip().equals(starttime))
			{
				pickspecifictime.click();
				break;
			}
		}
		
	}
	
	public void clickdate()
	{
		datedisplayed.click();
	}
	
	public String verifydateformat()
	{
		
		waitforelement(datedisplayed,40);
		String dateformat = datedisplayed.getText().strip();
		return dateformat;
	}
	
	public void movefromavailabletabs(String text)
	{
		Select righttab = new Select(availabletabs);
		righttab.selectByVisibleText(text);
		
	}
	

	public List<String> viewtabbar()
	{
		List<String> tabbaravailable = new ArrayList<>();
		for (WebElement tab : tabbar)
		{
		
			tabbaravailable.add(tab.getText());
			System.out.println("The tabs available are " +tab.getText());
			
		}
		return tabbaravailable;
	}
	
	public void movefromselectedtabs(String text)
	{
		Select lefttab = new Select(selectedtabs);
		lefttab.selectByVisibleText(text);
	}
	
	public String viewininavailabletab()
	{
		Select righttab = new Select(availabletabs);
		String availabletabremoved = righttab.getFirstSelectedOption().getText();
		return availabletabremoved;
	}
	
	
	
	public void clickleftarrow()
	{
		leftarrow.click();
	}
	
	public void clickcustomizetabs()
	{
		customizetabs.click();
	}
	
	public void clicktabarrow()
	{
		waitforelement(tabarrow,40);
		
		tabarrow.click();
	}
	
	
	
	public String lastnameinmenu()
	{
		String getlastnameusermenu = lastnameusermenu.getText();
		return getlastnameusermenu;
	}
	
	
	
	public String displayusername()
	{
		String usernamedisplay = username.getText();
		return usernamedisplay;
	}
	
	
	public void clickusername()
	{
		username.click();
	}
	
	public String namedisplayintail()
	{
		String namedisplay = seenusername.getText();
		return namedisplay;
	}
	

}
