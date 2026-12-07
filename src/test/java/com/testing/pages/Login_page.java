package com.testing.pages;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.testing.base.BasePage_Salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Login_page extends BasePage_Salesforce{
	
	WebDriver driver;
	public Login_page(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="username")
	WebElement username;

	@FindBy(name="Login")
	WebElement login;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="error")
	WebElement errormessage;
	
	@FindBy(id="userNavLabel")
	WebElement userdisplayed;
	

	@FindBy(xpath="//label[text()='Remember me']")
	WebElement rememberme;
	
	
	@FindBy(id="userNav-arrow")
	WebElement usermenu;
	
	@FindBy(linkText="Logout")
	WebElement logout;
	
	@FindBy(id="idcard-identity")
	WebElement usernameidcard;
	
	@FindBy(id="rememberUn")
	WebElement rememberUn;
	
	
	@FindBy(linkText="Forgot Your Password?")
	WebElement forgotpassword;
	
	@FindBy(id="continue")
	WebElement continuebutton;
	
	@FindBy(xpath="//p[contains(@class,'senttext')]")
	WebElement textmessage;
	
	@FindBy(xpath="//input[@type='email']")
	WebElement forgotemail;
	
	public void enterforgotemail()
	{
		forgotemail.sendKeys("shilpaaswath.cba811739bc454b@agentforce.com");
	}
	
	public String sendtextmessage()
	{
		String message = textmessage.getText();
		return message;
	}
	
	public void clickcontinue()
	{
		continuebutton.click();
	}
	
	public void clickforgotpassword()
	{
		forgotpassword.click();
	}
	
	public void enterUsername(String value)
	{
		waitforelement(username,50);
		username.sendKeys(value);
	}
	
	public void clickLogin()
	{
		waitforelement(login,50);
		login.click();
	}
	
	public void enterPassword(String value)
	{
		waitforelement(password,50);
		password.sendKeys(value);
	}
	
	public void clearPassword()
	{
		waitforelement(password,50);
		password.clear();
	}
	
	public String getErrormessage()
	{
		waitforelement(errormessage,50);
		return errormessage.getText();
		
	}
	
	public boolean homepage()
	{
		waitforelement(userdisplayed,50);
		return userdisplayed.isDisplayed();
	}
	
	public void checkrememberme()
	{
		rememberme.click();
	}
	
	public void clickusermenu()
	{
		waitforelement(userdisplayed,50);
		usermenu.click();
	}
	
	public void clicklogout()
	{
		logout.click();
	}
	
	
	public String gettextusernameidcard()
	{
		waitforelement(usernameidcard,50);
		String usernamedisplayed = usernameidcard.getText();
		return usernamedisplayed;
	}
	
	public boolean remembermechecked()
	{
		return(rememberUn.isSelected());
	}
	
	public String userdisplayed()
	{
		String username = userdisplayed.getText();
		return username;
	}
	
}
