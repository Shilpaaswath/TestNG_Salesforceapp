package com.testing.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testing.base.BasePage_Salesforce;

public class Oppurtunity_Page extends BasePage_Salesforce {
	
	WebDriver driver;
	public Oppurtunity_Page(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(linkText="Opportunities")
	WebElement oppurtunity;
	
	@FindBy(id="fcf")
	WebElement optydropdownlist;
	
	@FindBy(xpath = "//td[contains(@class,'pbButton')]/input[@title='New']")
	WebElement createnewopportunity;
	
	@FindBy(id="opp3")
	WebElement opportunityname;
	
	@FindBy(className="lookupIcon")
	WebElement lookupicon;
	
	@FindBy(xpath ="//frame[@title='Results']")
	WebElement loopupframe;
	
	@FindBy(linkText = "seleniumaccountname")
	WebElement selectaccountname;
	
    @FindBy(id="opp9")
    WebElement date;
    
    @FindBy(id="opp11")
    WebElement probability;
    
    @FindBy(xpath="//td[@class='pbButtonb']//input[@title='Save']")
    WebElement savebutton;
    
    @FindBy(id="opp3_ileinner")
    WebElement opputunityadded;
    
    
    @FindBy(linkText="Opportunity Pipeline")
    WebElement opportunitypipeline;
    
    @FindBy(xpath="//h1[contains(@class,'noSecondHeader')]")
    WebElement headerpage;
    
    @FindBy(xpath="//table[@class='reportTable tabularReportTable']/tbody/tr[.//td/a]")
    List<WebElement> opportunityrows;
    
    By opportunitypipelinerow = By.xpath(".//td[5]/a");
    
    By stuckopportunityrow = By.xpath(".//td[4]/a");
    
    @FindBy(linkText="Stuck Opportunities")
    WebElement stuckopportunity;
    
    
    @FindBy(id="quarter_q")
    WebElement QuarterlyInterval;
    
    @FindBy(id="open")
    WebElement QuarterlyInclude;
    
	@FindBy(xpath="//input[@value='Run Report']")
	WebElement runreport;
	
	
	 
    public List<String> viewquartersummartreport()
    {
    	List<String> quartersummaryreport = new ArrayList<>();
 
		for (WebElement quarterreport : opportunityrows)
		{
			//Secondpath runs inside the tr we have .//
			WebElement quarterreportnames = quarterreport.findElement(stuckopportunityrow);
			quartersummaryreport.add(quarterreportnames.getText());
			
		}
		return quartersummaryreport;
	
    }
	
	
	public void runreport()
	{
		runreport.click();
	}
	
    
    
    public void selectquarterlyinclude(String text)
    {
    	 selectclassbyvisibletext(QuarterlyInclude,text);
    }
    
    
    
    
    public void selectquarterlyinterval(String text)
    {
    	 selectclassbyvisibletext(QuarterlyInterval,text);
    }
    
    
    
    
    public List<String> viewstuckopportunitypipelined()
    {
    	List<String> stuckoopurtunitynames = new ArrayList<>();
 
		for (WebElement stuckopportunity : opportunityrows)
		{
			//Secondpath runs inside the tr we have .//
			WebElement stuckoppurtunityName = stuckopportunity.findElement(stuckopportunityrow);
			stuckoopurtunitynames.add(stuckoppurtunityName.getText());
			
		}
		return stuckoopurtunitynames;
	
    }
    
    public void clickstuckopportunity()
    {
    	waitforelement(stuckopportunity,30);
    	stuckopportunity.click();
    }
    
    
    public List<String> viewapportunitiespipelined()
    {
    	List<String> oopurtunitynames = new ArrayList<>();
 
		for (WebElement opportunity : opportunityrows)
		{
			//Secondpath runs inside the tr we have .//
			WebElement oppurtunityName = opportunity.findElement(opportunitypipelinerow);
			oopurtunitynames.add(oppurtunityName.getText());
			
		}
		return oopurtunitynames;
	
    }
    
    public String getdisplaypagetext()
    {
    	String displayedpag= headerpage.getText();
    	return displayedpag;
    }

    public void clickopportunitypipeline()
    {
    	waitforelement(opportunitypipeline,30);
    	opportunitypipeline.click();
    }
    
    public String checkopportunityadded()
    {
    	String addedoppurtunity=opputunityadded.getText();
    	return addedoppurtunity;
    }
    
    public void clicksave()
    {
    	savebutton.click();
    }
    
   
 
    
    public void selectprobability(String text)
    {
    	selectclassbyvisibletext(probability ,text);
  	
    	
    }
    
    public void enterdate()
    {
    	
    	waitforelement(date,30);
    	String dateentry = gettodaydate();
    	date.sendKeys(dateentry);
    	
    }
    
 
    
    
	
	public void selectaccountnamefromloopup()
	{
		
		String parentwindow = parentwindowhandle();
	
		waitforelement(lookupicon,30);
		lookupicon.click();
		Set<String> childwindows = childwindowhandles();
		for (String window : childwindows)
		{
			if(!window.equals(parentwindow))
			{
				switchtochildwindow(window);
				switchtoprofileframe(loopupframe);
				
				selectaccountname.click();
				switchtoparentwindow(parentwindow);
			}
		}
	}
	
	public String enteropportunityname(String opportunitynamenetered)
	{
		String opportunitynamewithrandom = generateUniqueName(opportunitynamenetered);
		opportunityname.sendKeys(opportunitynamewithrandom);
		return opportunitynamewithrandom;
		
	}
	
	public void clicknewopportunity()
	{
		waitforelement(createnewopportunity,30);
		createnewopportunity.click();
	}
	
	
    public List opportunitespresent()
    {
    	Select dropdownlist = new Select(optydropdownlist);
		List<WebElement> optionspresent = dropdownlist.getOptions();
		return optionspresent;
	
			
    }
	
	
	public void clickoppurtunity()
	{
		waitforelement(oppurtunity,30);
		oppurtunity.click();
	}
	
	

	
	

}
