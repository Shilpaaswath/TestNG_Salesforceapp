package com.testing.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testing.base.BasePage_Salesforce;

public class Usermenu_page extends BasePage_Salesforce {
	
	//WebDriver driver;
	public Usermenu_page(WebDriver driver) {
		super(driver);
	}

	@FindBy(id="userNav-arrow")
	WebElement usernavarrow;
	
	@FindBy(xpath="//div[@id='userNav-menuItems']/a")
	List<WebElement> menuitems;
	
	@FindBy(linkText="Developer Console")
	WebElement developerconsole;
	
	@FindBy(linkText="Logout")
	WebElement logout;
    
	@FindBy(xpath="//a[@title='My Settings']")
	WebElement mysettingstitle;
	
	@FindBy(id="PersonalInfo_font")
	WebElement personalinfo;
	
	@FindBy(id="LoginHistory_font")
	WebElement loginhistory;
	
	@FindBy(partialLinkText="Download login history")
	WebElement downloadloginhistory;
	
	@FindBy(id="DisplayAndLayout_font")
	WebElement displayAndLayoutfont;
	
	@FindBy(id="CustomizeTabs_font")
	WebElement customizeTabsfont;
	
	@FindBy(id="p4")
	WebElement customapp;
	
	@FindBy(xpath = "(//select[@multiple='multiple'])[1]" )
	WebElement availabletabs;
	
	@FindBy(className="rightArrowIcon")
	WebElement rightArrowIcon;
	
	@FindBy(className="leftArrowIcon")
	WebElement leftArrowIcon;
	
	@FindBy(xpath="(//select[@multiple='multiple'])[2]")
	WebElement selectedtabs;
	
	@FindBy(name="save")
	WebElement save;
	
	@FindBy(partialLinkText="Email")
	WebElement email;
	
	
	@FindBy(id="EmailSettings_font")
	WebElement emailsettingsfont;
	
	@FindBy(id="sender_name")
	WebElement sendername;
	
	@FindBy(id="sender_email")
	WebElement senderemail;
	
	@FindBy(id="auto_bcc1")
	WebElement autobcc1;
	
	@FindBy(xpath="//div[@class='messageText']")
	WebElement savedmessage;
	
	@FindBy(id="CalendarAndReminders_font")
	WebElement calendarAndRemindersfont;
	
	@FindBy(id="Reminders_font")
	WebElement remindersfont;
	
	@FindBy(id="testbtn")
	WebElement testbtn;
	
	@FindBy(xpath="(//div[@class='subject'])[1]")
	WebElement sampleevent;
	
	@FindBy(xpath="//a[@title='My Profile']")
	WebElement myprofile;
	
	@FindBy(xpath="(//img[@title='Edit Profile'])[1]")
	WebElement editprofile;
	
	@FindBy(xpath = "//iframe[@id='contactInfoContentId']")
	WebElement contactprofileframe;
	
	@FindBy(id="aboutTab")
	WebElement abouttab;
	

	@FindBy(id="lastName")
	WebElement lastName;
	
	@FindBy(xpath="//input[@value='Save All']")
	WebElement saveall;
	
	@FindBy(className ="publisherattachtext" )
	WebElement publisherattachtext;
	
	@FindBy(xpath="//iframe[contains(@title,'Rich Text Editor')]")
	WebElement publistrichtextframe;
	
	@FindBy(xpath = "//body[contains(@aria-label,'Rich Text Editor')]")
	WebElement posttext;
	
	@FindBy(id = "publishersharebutton")
	WebElement publishersharebutton;
	
	@FindBy(xpath="//span[contains(@class,'feeditemtext')]/p")
	WebElement postvaluetext;
	
	@FindBy(xpath = "//span[text()='File']")
	WebElement file;
	
	@FindBy(id = "chatterUploadFileAction")
	WebElement chatterUploadFileAction;
	
	@FindBy(id ="chatterFile" )
	WebElement chatterFile;
	

	By uploadProgressDialog = By.id("uploadProgressDialog");
	
	@FindBy(xpath="//img[contains(@title,'Creating preview')]")
	WebElement createpreview;
	
	@FindBy(xpath="//span[text()='More Actions']")
	WebElement moreactions;
	
	@FindBy(xpath = "//span[text()='View File Details']")
	WebElement viewfiledetails;
	
	@FindBy(id="fileTitle")
	WebElement filetitle;
	
	@FindBy(xpath="//img[@alt='Salesforcetext']")
	WebElement salesforcetextcopy;
	
	@FindBy(className="pageImg")
	WebElement previewpage;
	
	@FindBy(xpath="//button[@title='Close']")
	WebElement close;
	
	@FindBy(id="userNavLabel")
	WebElement userlabel;
	
	@FindBy(id="displayBadge")
	WebElement moderator;

	
	
	@FindBy(id="displayBadge")
	WebElement updatedmoderator;
	
	
	@FindBy(id="uploadLink")
	WebElement addphoto;
	
	@FindBy(id="deletePhoto")
	WebElement deletephoto;
	
	@FindBy(id="uploadPhotoContentId")
	WebElement uploadPhotoContentId;
	
	@FindBy(id="simpleDialog0button0")
	WebElement okdeletephoto;;
	
	@FindBy(xpath="//input[@class='fileInput']")
	WebElement fileinput;
	
	@FindBy(id="j_id0:uploadFileForm:uploadBtn")
	WebElement submit1;
	
	@FindBy(id="j_id0:j_id7:save")
	WebElement submit2;
	
	@FindBy(linkText="Delete")
	WebElement delete;
	
	@FindBy(xpath = "//iframe[@title='sessionserver']")
	WebElement iframesession;
	
	@FindBy(xpath="//input[@value='OK']")
	WebElement ok;
	
	By photobackgroud = By.cssSelector("div.overlayBackground");
	

	
	
	
	public void movetomupdatedoderator()
	{
		
		waitforelementinvisible(photobackgroud,50);
		waitforelement(updatedmoderator, 30);
		actionmovetoelement(updatedmoderator);
	}
	
	public void clickokdeletephoto()
	{
		waitforelement(okdeletephoto,40);
		okdeletephoto.click();
		
	}
	
	public void deletephoto()
	{
		
		deletephoto.click();
		
	}
	
	
	
	
	public void submitphoto()
	{
		submit1.click();
		waitforelement(submit2,50);
		submit2.click();
		switchtodefaultcontent();
		
	}
	
	
	 
	  
	
	public void uploadphoto(String photopath)
	{
		switchtoprofileframe(uploadPhotoContentId);
	
		fileinput.sendKeys(photopath);
		
	}
	
	public void movetomoderator()
	{
		actionmovetoelement(moderator);
	}
	
	
	public void addphoto()
	{
		 waitforelement(addphoto, 30);
		 addphoto.click();
		
	}
	

	
	public void iframeOK()
	{
		switchtoprofileframe(iframesession);
		ok.click();
		switchtodefaultcontent();
		
	}

	
	public void userlable()
	{
		waitforelement(userlabel,50);
		userlabel.click();
	}
	
	
	
	public void close()
	{
		close.click();
	}
	
	

	public String previewpagedetail()
	{
		waitforelement(previewpage,160);
		String pagedetails = previewpage.getAttribute("alt");
		return pagedetails;
		
	}
	
	
	
    public void clicksalesforcetextcopy()
    {
    	waitforelement(salesforcetextcopy,100);
    	salesforcetextcopy.click();
    }
    

    public void movetosalesforcetextcopy()
    {
    	waitforelement(salesforcetextcopy,100);
    	actionmovetoelement(salesforcetextcopy);
    }
	
    
    
	public void clickviewfiledetails()
	{
		waitforelement(viewfiledetails,30);
		actionclickelement(viewfiledetails);
		
     
	
	}
		
		
     public String filetitle()
     {
		waitforelement(filetitle,90);
		String filename=filetitle.getText();
		return filename;
	}
	
	
	
	public void moreactions()
	{
		
		waitforelement(moreactions,80);
		moreactions.click();
		
	}
	
	
	public boolean imgcreatepreviewdisplayed()
	{
		waitforelementinvisible(uploadProgressDialog,80);
	    waitforelement(createpreview, 30);
		
		return !createpreview.isDisplayed();
	}
		
	
	public void chatterFile(String filepath)
	{
		   waitforelement(chatterFile, 50);
		chatterFile.sendKeys(filepath);
	}
	

	public void chatterUploadFileAction()
	{
		waitforelement(chatterUploadFileAction,50);
		chatterUploadFileAction.click();
	}
	
	public void file()
	{
		
	   waitforelementinvisible(photobackgroud, 50);
		waitforelement(file,50);
		file.click();
	}
	
	
	
	

	
	public String postvaluetext()
	{
		waitforelement(postvaluetext,50);
		String postvaluetextcontent = postvaluetext.getText();
		return postvaluetextcontent;	
	}
	
	
	public void publishersharebutton()
	{
		switchtodefaultcontent();
		waitforelement(publishersharebutton,50);
		publishersharebutton.click();
	}
	
	
	public void posttext(String posttextcontent)
	{
	
	  switchtoprofileframe(publistrichtextframe);
	  posttext.click();
	  posttext.sendKeys(posttextcontent);
	  
	}
	
	
	public void publisherattachtext()
	{
		
		switchtodefaultcontent();
		waitforelement(publisherattachtext,50);
		publisherattachtext.click();
	}
	
	
	
	public void switchtodefaultcontent()
	{
		driver.switchTo().defaultContent();
	}
	
	public void saveall()
	{
		saveall.click();
	}
	
	public void clearlastname()
	{
		lastName.clear();
	}
	
	public void lastname()
	{
		lastName.sendKeys("Ashwath");
	}
	
	
	public void aboutTab()
	{
		switchtoprofileframe(contactprofileframe);
		abouttab.click();
	}

	


	
	public void editprofile()
	{
	  editprofile.click();
	}
	
	
	public void myprofile()
	{
	
	  myprofile.click();
	}
	
	public String sampleventtext()
	{
		String sampleeventtext = sampleevent.getText();
		return sampleeventtext;
	}
	
	

	
	public void testbtn()
	{
		testbtn.click();
	}
	
	public void remindersfont()
	{
		remindersfont.click();
	}
	
	
	
	public void calendarAndRemindersfont()
	{
		calendarAndRemindersfont.click();
	}
	
	

	
	public String savedmessage()
	{
		String emailsavedmessage = savedmessage.getText();
		return emailsavedmessage;
	}
	
	
	
	public void alertwindow()
	{
	   Alert alert= driver.switchTo().alert();
	   alert.accept();
	}
	
	public void autobcc1()
	{
	 autobcc1.click();
	}
	
	
	
	
	public void senderemail()
	{
	
	  senderemail.clear();
	  senderemail.sendKeys("Shilpabcc@gmail.com");
	}
	
	
	
	public void sendername()
	{
	sendername.sendKeys("Shilpa bcc");
	}
	
	public void emailclick()
	{
	  waitforelement(email,50);
	 email.click();
	}
	
	
	public void emailsettingsfont()
	{
	emailsettingsfont.click();
	}

	

	
	
	
	public void save()
	{
     waitforelement(save,50);
	 save.click();
	}
	
	
	public void selectedtabs()
	{
	  waitforelement(selectedtabs,50);
	  Select lefttab = new Select(selectedtabs);
	  lefttab.selectByVisibleText("Reports");
	}
	
	public void rightArrowIcon()
	{
      waitforelement(rightArrowIcon,50);
	  rightArrowIcon.click();
	}
	
	public void availabletabs()
	{
		waitforelement(availabletabs,50);
		Select righttab = new Select(availabletabs);
		righttab.selectByVisibleText("Reports");
	}
	
	public void leftArrowIcon()
	{
      waitforelement(rightArrowIcon,50);
	  leftArrowIcon.click();
	}
	
	
	
	
	public void customapp()
	{
		waitforelement(customapp,50);
		Select content = new Select(customapp);
		content.selectByVisibleText("Salesforce Chatter");
	}
	
	
   public void displayAndLayoutfont()
   {
	   waitforelement(displayAndLayoutfont,50);
	   displayAndLayoutfont.click();
   }

   public void customizeTabsfont()
   {
	   customizeTabsfont.click();
   }
	
	public void usernavarrow()
	{
		waitforelement(usernavarrow,50);
		usernavarrow.click();
	}
	
	public List<String> getmenuitemslist()
	{
		
		List<String> actualmenutextlist = new ArrayList<>();
		for(WebElement menu :menuitems)
		{
			actualmenutextlist.add(menu.getText().trim());
		}
		
		return actualmenutextlist;
		
		
	}
	
	public String parentgetwindowhandle()
	{
		String parent = driver.getWindowHandle();
		return parent;
	}
	
	public Set childgetwindowhandles()
	{
	
		implicitwait();
		Set<String> windows = driver.getWindowHandles();
		return windows;
	}
	
	
	
	public WebDriver switchtowindow(String window)
	{
		WebDriver switchwindow = driver.switchTo().window(window);
		return switchwindow;
	}
	
	public void developerconsole()
	{
		developerconsole.click();
	}
	
	public void logout()
	{
		logout.click();
	}
	
	public String getcurrenturl()
	{
		String actualurl = driver.getCurrentUrl();
		return actualurl;
	}
	
	
	public void mysettings()
	{
		mysettingstitle.click();
	}
	
	public void personalinfo()
	{
		waitforelement(personalinfo,50);
		personalinfo.click();
	}
	
	public void loginhistory()
	{
		
		loginhistory.click();
	}

	public void downloadloginhistory()
	{
		downloadloginhistory.click();
	}
	
	
}
