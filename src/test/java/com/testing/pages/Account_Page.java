package com.testing.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testing.base.BasePage_Salesforce;

public class Account_Page extends BasePage_Salesforce {
	
	WebDriver driver;
	public Account_Page(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(linkText="Accounts")
	WebElement Accounts;
	
	@FindBy(xpath="//input[@name='new']")
	WebElement newaccountbutton;
	
	@FindBy(id="acc2")
	WebElement accountname;
	
	@FindBy(id="acc6")
	WebElement type;
	
	@FindBy(xpath = "//select[@tabindex='28']" )	
	WebElement prioritydropdown;
	
	@FindBy(xpath="//input[@name='save']")
	WebElement save;
	
	@FindBy(className="pageDescription")
	WebElement pageDescription;
	
	@FindBy(linkText="Create New View")
	WebElement  newview;
	
	@FindBy(id = "fname")
	WebElement fname;
	
	@FindBy(id = "devname" )
	WebElement viewuniquename;
	
	
	@FindBy(xpath="//div[@class='pbHeader']//input[@name='save']")
	WebElement saveview;
	
	@FindBy(xpath="//select[@class='title']")
	WebElement viewdropdownlist;
	
	
	@FindBy(xpath = "//select[@id='fcf']")
    WebElement viewdropdowm;
	
	@FindBy(linkText="Edit")
	WebElement edit;
	
	
	@FindBy(xpath="//select[@id='fcol1']")
	WebElement Additionalfieldlist;
	
	@FindBy(xpath="//select[@id='fop1']")
	WebElement Opeartorlist;
	
	@FindBy(id="fval1")
	WebElement operatortext;
	
	@FindBy(id ="colselector_select_0" )
	WebElement availablefieldsdropdown;
	
	@FindBy(className="rightArrowIcon")
	WebElement rightArrowIcon;
	
	@FindBy(xpath="//select[@class='title']")
	WebElement Viewlist;
	
	@FindBy(xpath="//div[@title='Last Activity']")
	WebElement lastactivity;
	
	 @FindBy(linkText="Merge Accounts")
	 WebElement mergeaccounts;
	 
	 @FindBy(xpath="//input[@title='Find Accounts']")
	 WebElement findaccounts;
	 
	 @FindBy(xpath="//input[@value='Find Accounts']")
	 
	 WebElement findaccountclick;
	 
	 @FindBy(xpath="//div[@class='pbBody']//tbody/tr[contains(@class,'dataRow')]")
	 List<WebElement> rows;
	 
	// FindBy is fine here because 'rows' are searched from the whole page (driver)
	 
	 @FindBy(xpath ="./th/input[@type='checkbox']")
	 WebElement checkbox;
	 
	 
	// By' is required here so we can pass it into row.findElement(...)
	 By rowcheckbox = By.xpath("./th/input[@type='checkbox']");
	 
	 
	 @FindBy(xpath="//input[@value=' Next ']")
	 WebElement next;
	 
	 @FindBy(xpath="//input[@title='Merge']")
	 WebElement merge;
	 
	 @FindBy(xpath="//div[@class='hotListElement']//tr[contains(@class,'dataRow')]//th//a")
	 WebElement Accountnamedisplay;
	 
	 
	 @FindBy(linkText="Accounts with last activity > 30 days")
	 WebElement lastactivityaccounts;
	 
	 @FindBy(xpath="//input[@name='dateColumn']")
	 WebElement dateColumn;
	 
	 
	 @FindBy(xpath="//div[@class='x-combo-list-inner']//div[contains(@class,'x-combo-list-item')]")
	 
	 List<WebElement> datefieldlist;
	 
	 
	 @FindBy(name="startDate")
	 WebElement startDate;
	 
	 @FindBy(name="endDate")
	 WebElement endDate;
	 
	 @FindBy(xpath="//td[.//button[text()='Save As']]/preceding-sibling::td//button[text()='Save']")
	 WebElement savebutton;
	 
	 
	 @FindBy(xpath="//input[@name='reportName']")
	 WebElement reportName;
	 
	 @FindBy(xpath="//input[@name='reportDevName']")
	 WebElement reportdevname;
	 
	 @FindBy(xpath="//td[.//button[text()='Cancel']]/preceding-sibling::td//button[text()='Save']")
	 WebElement savereport;
	 
	 @FindBy(xpath="//td[.//button[text()='Save As']]/following-sibling::td//button[text()='Run Report']")
	 WebElement runreport;
	 
	 
	 
	 public void clickrunreport()
	 {
		 waitforelement(runreport,70);
		 runreport.click();
	 }
	 
	 
	 
	 public void clicksavereport()
	 {
		 waitforelement(savereport,50);
		 savereport.click();
	 }
	 
	 
	 public void clearreportuniquename()
	 {
		 waitforelement(reportdevname,50);
		 reportdevname.clear();
	 }
	
	 
	 public void enterreportdevname(String reportnamedev)
	 {
		 reportdevname.sendKeys(reportnamedev);
	 }
	 
	 public void enterreportname(String reportname)
	 {
		 reportName.sendKeys(reportname);
	 }
	 
	   
	 
	 public void savebutton()
	 {
		
		 waitforelement(savebutton,30);
		 savebutton.click();
	 }
	 
	
	 
	 
	 public void enterendDate()
	 {
		 endDate.clear();
		 endDate.sendKeys(gettodaydate());
		 endDate.sendKeys(Keys.TAB);
	 }
	 
	 
	 public void enterstartDate()
	 {
		 startDate.sendKeys(gettodaydate());
		 startDate.sendKeys(Keys.TAB);
	 }
	 
	 
	 
	 public void datefieldlist()
	 
	 {
		 for (WebElement datafield : datefieldlist)
	      {
	    	  if (datafield.getText().equals("Last Modified Date"))
	    	  {
	    		  datafield.click();
	    		  break;
	    	  }
	      }
	 }
	 
	 
	 public void clickdateColumn()
	 {
		 dateColumn.click();
	 }
	

	 
	 
	 public void clicklastactivityaccount()
	 {
		 lastactivityaccounts.click();
	 }
	
	 
	 
	 
	public String Accountnamedisplay()
	{
		 String Mergedavccountname = Accountnamedisplay.getText();
		 return Mergedavccountname;
	}
	 
	 public String clickmerge()
	 {
		 merge.click();
		 String alertmessage = alertgettext();
		 alertaccept();
		 return alertmessage;
		 
		 
	 }
	 

	 
	 
	 public void clicknext()
	 {
		 next.click();
	 }
	 

	 
	 public void checktwodatarows()
	 {
		   if(rows.size()>3)
		      {
		      int count = 0;
		      for (WebElement row : rows)
		      {	 
		    	  WebElement checkbox = row.findElement(rowcheckbox);
		    	  if(!checkbox.isSelected())
		    	  {
		    	      checkbox.click();
		    	  }
		    	  count++;
		    	  if (count==2)
		    	  {
		    		  break;
		    	  }
		      }
		      }
	 }
	 
	 public void findaccountclick()
	 {
		 findaccountclick.click();
	 }
	 public void enterfindaccounts(String accountname)
	 {
		 findaccounts.sendKeys(accountname);
	 }
	 
	 
	 public void mergeaccounts()
	 {
		 mergeaccounts.click();
	 }
	 
	
	public boolean lastactivitydisplayed()
	{
		boolean isdisplayed = lastactivity.isDisplayed();
		return isdisplayed;
	}



	
	public String viewlist()
	{
      Select viewlistvisible = new Select(Viewlist);
      String displayedview = viewlistvisible.getFirstSelectedOption().getText();
      return displayedview;
	}
	
	public void rightArrowIconclick()
	{
		rightArrowIcon.click();
	}
	
    public void availablefieldsdrodown(String fielddropdowmn)
    {
    	waitforelement(availablefieldsdropdown,30);
    	selectclassbyvisibletext(availablefieldsdropdown, fielddropdowmn);

    }
    
	
	public void operatortext(String operatortextvalue)
	{
		waitforelement(operatortext,30);
		operatortext.sendKeys(operatortextvalue);
	}
	

	
	
	public void operatorlist(String operator)
	{
		waitforelement(Opeartorlist,30);
		selectclassbyvisibletext(Opeartorlist, operator);
	}
 
	public void additionafieldlist(String fieldlist)
	{
		
		selectclassbyvisibletext(Additionalfieldlist, fieldlist);
    
	}
	
	
	public String editviewname(String viewnameentered)
	{
		fname.clear();
		String editedviewname = generateUniqueName(viewnameentered);
		fname.sendKeys(editedviewname);
		return editedviewname;
		
		
	}

	public void edit()
	{
		edit.click();
	}
	
	public void viewdropdowm(String viewaccount)
	{
		
		waitforelement(viewdropdowm,50);
		selectclassbyvisibletext(viewdropdowm,viewaccount);
	  
	}
	

	
	
	public boolean viewdropdownlist(String viewname)
	{
		  Select viewdropdown = new Select(viewdropdownlist);
	        boolean ispresent = false;
	        
	    
	        for (WebElement options : viewdropdown.getOptions()) {
	            if (options.getText().trim().equals(viewname)) {
	                ispresent = true;
	                break;
	            }
	        }
	        
	        return ispresent;
	}
	
	
	public void saveview()
	{
		waitforelement(saveview,50);
		saveview.click();
	}
	
	public void viewuniquename(String enterviewuniquename)
	{
		String viewuniquenameenter = generateUniqueName(enterviewuniquename);
		viewuniquename.sendKeys(viewuniquenameenter);
	}
	
	public String viewname(String viewaccountname)
	{
		String viewname = generateUniqueName(viewaccountname);
		fname.sendKeys(viewname);
		return viewname;
	}
	
	public void newview()
	{
		newview.click();
	}
	
	
	
	public String pageDescription()
	{
	
	String Displayedaccountname = pageDescription.getText();
	return Displayedaccountname;
	}
	
	
	public void save()
	{
	
       save.click();
	}
	
	public void prioritydropdown(String text)
	{
		
		
		selectclassbyvisibletext(prioritydropdown,text);

	}
	
	public void type(String value)
	{
		
		selectclassbyvalue(type,value);

	}
	
	
	
	public String Enteraccountname(String accountnameentered)
	{
		String uniquename = generateUniqueName(accountnameentered);
		accountname.sendKeys(uniquename);
		return uniquename;
	}
	
	

	
	public void newaccountname()
	{
		newaccountbutton.click();
	}
	
	public void clickaccounts()
	{
		waitforelement(Accounts,50);
		Accounts.click();
	}
	

	

}
