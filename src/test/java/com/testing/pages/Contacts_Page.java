package com.testing.pages;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testing.base.BasePage_Salesforce;

public class Contacts_Page  extends BasePage_Salesforce {
	
	WebDriver driver;
	public Contacts_Page(WebDriver driver) {
		super(driver);
	
	}

	
	 @FindBy(linkText="Contacts")
	 WebElement contacts;
	 
	 @FindBy(xpath="//input[@name='new']")
	 WebElement newcontact;
	 
	 @FindBy(id="name_lastcon2")
	 WebElement lastname;
	 
	 @FindBy(xpath = "//input[@name='save']")
	 WebElement save;
	 
	 @FindBy(xpath = "//h2[@class='pageDescription']")
	 WebElement contactpage;
	 
	 @FindBy(id= "hotlist_mode")
	 WebElement recent;
	 
	 @FindBy(xpath="//div[@class='pbBody']//tr[contains(@class,'dataRow')]")
	 List<WebElement> rows;
	 
	 @FindBy(id="fcf")
	WebElement viewdropdownlist;
	 
	 @FindBy(className="title")
	WebElement selectedcontactlist;
	 
	 @FindBy(xpath="//input[@value=' New ']")
	 WebElement newcontact1;
	 
	 @FindBy(linkText="Home")
	 WebElement home;
	 
	 
	 @FindBy(id="createNewButton")
	WebElement homenew;
	 
	 @FindBy(xpath = "//div[@class='menuButtonMenu']/a")
	 List<WebElement>  createmenulist;
	 
	 
	 @FindBy(xpath="//div[@class='errorMsg']")
	 WebElement errormessage;
	 
	 @FindBy(xpath ="//input[@value='Cancel']" )
	 WebElement cancel;
	 
	 @FindBy(xpath = "//div[@class='pbBody']//tr[contains(@class,'dataRow')]")
	List<WebElement> rowslist;
	 
	 By specificrow = By.xpath(".//th/a");
	 
	 @FindBy(xpath = "//input[@name='save_new']")
	 WebElement savenew;
	 
	 @FindBy(xpath = "//div[@class='mruItem']/a/span")
	 WebElement createdcontact;
	 
	 public String verifycontactcreated()
	 {
		 String contactcreated = createdcontact.getText();
		 return contactcreated;
	 }
	 
	 public void clicksavenew()
	 {
		 savenew.click();
	 }
	 
	 
	 public boolean viewverifyviewnamenotcreated(String viewname)
	 {
			boolean isnotcreated = false;
	    	for(WebElement row :rowslist)
	    	{
	    		WebElement specificrowname = row.findElement(specificrow);
	    		if(specificrowname.getText().equals(viewname))
	    		{
	    			isnotcreated =true;
	    			break;
	    		}
	    	}
	    	
	    	return isnotcreated;
	 }
	 
	 public void clickcancel()
	 {
		 waitforelement(contacts,50);
		 cancel.click();
	 }
	 
	 
	 
	 public String showerrormessage()
	 {
		 String errormessageshown = errormessage.getText();
		 return errormessageshown;
	 }
	 
	 
	 
	 
	 public void clickcontactfrommenu()
	 {
			for(WebElement menu : createmenulist)
			{
				if (menu.getText().equals("Contact"))
					
				{
					
				   menu.click();
				}
			}
			
	 }
	 
	 
	 
	 public void clicnewinhome()
	 {
		 waitforelement(contacts,50);
		 homenew.click();
	 }
	 
	 
	 public void clickhome()
	 {
		 waitforelement(contacts,50);
		 home.click();
	 }

	 
	 
	 public void clicknewcontact()
	 {
		 waitforelement(contacts,50);
		 newcontact1.click();
	 }

	 
	 
	 
    public String contactselected()
	   {
	    	Select dropdownlist = new Select(selectedcontactlist);
	    	String selectedcontact = dropdownlist.getFirstSelectedOption().getText();
	    	return selectedcontact;
			
				
	   }
		
	 
	 
	 public void selectmycontacts(String text)
	 {
		 selectclassbyvisibletext(viewdropdownlist,text);
	 }
	 
	 
	 public int countrowcount()
	 {
			int rowcount = rows.size();
			return rowcount;
	 }
	 
	 
	 
	 
	 public void selectrecentlycreated(String text)
	 {
		 selectclassbyvisibletext(recent,text);		
		 
	 }
	 
	 
	
	 
	 public String showcontactpagename()
	 {
		 String displaycontactpage = contactpage.getText();
		 return displaycontactpage;
	 }
	 
	 public void savecontact()
	 {
		 save.click();
	 }
	 
	 public String enterlastname(String lastnameentry)
	 {
		 String viewuniquenameenter = generateUniqueName(lastnameentry);
		 lastname.sendKeys(viewuniquenameenter);
		 return viewuniquenameenter;
	 }
	 
	 
	 public void clicknewbutton()
	 {
		 newcontact.click();
	 }
	 
	 public void clickcontacts()
	 {
		 waitforelement(contacts,50);
		 contacts.click();
	 }
}
