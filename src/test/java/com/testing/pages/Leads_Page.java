package com.testing.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testing.base.BasePage_Salesforce;

public class Leads_Page extends BasePage_Salesforce {
	
	WebDriver driver;
	public Leads_Page(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(linkText="Leads")
	WebElement leads;
	
	@FindBy(xpath="//h1[@class='pageType']")
	WebElement pagetype;
	
	
	@FindBy(id="fcf")
	WebElement viewleads;
	
	@FindBy(xpath="//input[@title='Go!']")
	WebElement go;
	
	@FindBy(name="fcf")
	WebElement viewleadspage;
	
	@FindBy(xpath="//input[@name='new']")
	WebElement newlead;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement leadpage;
	
	
	@FindBy(id ="name_lastlea2" )
	WebElement lastname;
	
	@FindBy(id ="lea3" )
	WebElement companyname;
	
	@FindBy(xpath="//input[@name='save']")
	WebElement savebutton;
	
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedescrip;
	
	public String getpagename()
	{
		String NewLeadpage = pagedescrip.getText();
		return NewLeadpage;
	}
	
	
	public void clicksave()
	{
		savebutton.click();
	}
	
	
	
	
	public void entercompanyname(String companynameentered)
	{
		companyname.sendKeys(companynameentered);
	}
	
	public void enterlastname(String lastnameentered)
	{
		lastname.sendKeys(lastnameentered);
	}
	
	public String getdisplaypage()
	{
		String Leadpage= leadpage.getText();
		return Leadpage;
	}
	
	public void clicknew()

	{
		waitforelement(newlead,50);
		newlead.click();
	}
	
	
	
	
	public String verifyselectedleadoption()
	{
		String Leadselected = selectclassbygetfirstselectedoption(viewleadspage);
		return Leadselected;
	}
	
	public void clickgo()
	{
		go.click();
	}
	
	public void selectleads(String text)
	{
		 selectclassbyvisibletext(viewleads,text);
	}
	
	public List<String> verifyleadsdropdown()
	{
		Select viewleadslist = new Select(viewleads);
		List<WebElement> leadslist = viewleadslist.getOptions();
		List<String> actualviewleadslist = new ArrayList<>();
		for (WebElement lead : leadslist)
		{
			actualviewleadslist.add(lead.getText());
		}
		
		return actualviewleadslist;
	}
	
	
	
	
	public String displaypagetype()
	{
		String Displayedpage = pagetype.getText();
		return Displayedpage;
	}
	

	
	
	
	public void clickleads()
	{
		waitforelement(leads,50);
		leads.click();
	}
	
	

}
