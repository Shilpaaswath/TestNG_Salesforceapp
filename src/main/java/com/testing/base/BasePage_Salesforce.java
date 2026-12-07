package com.testing.base;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage_Salesforce {
	
	protected WebDriver driver;
	public BasePage_Salesforce(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void waitforelement(WebElement element,int time)
	{
		WebDriverWait wait = new WebDriverWait(driver,time);
		wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOf(element));
			
	}
	
	public void waitforelementinvisible(By locator,int time)
	{
		WebDriverWait wait = new WebDriverWait(driver,time);
		wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.invisibilityOfElementLocated(locator));
			
	}
	
	public void waitforelementclickable(WebElement element,int time)
	{
		WebDriverWait wait = new WebDriverWait(driver,time);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.ext-el-mask")));
		wait.until(ExpectedConditions.elementToBeClickable(element));
			
	}
	
	public void implicitwait()
	{
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}
	

	public void switchtoprofileframe(WebElement frameElement)
	{
		driver.switchTo().frame(frameElement);
	}
	
	public void switchtodefaultcontent()
	{
		driver.switchTo().defaultContent();
	}

	 
	public void actionclickelement(WebElement element)
	{
		 Actions action = new Actions(driver);
		 action.click(element).perform();
	}
	public void actionmovetoelement(WebElement element)
	{
		 Actions action = new Actions(driver);
		 action.moveToElement(element).perform();
	}
	
	
	public void selectclassbyvisibletext(WebElement element ,String text)
	{
		Select selectelement = new Select(element);
		selectelement.selectByVisibleText(text);
	}
	
	public void selectclassbyvalue(WebElement element ,String text)
	{
		Select selectelement = new Select(element);
		selectelement.selectByValue(text);
	}
	
	public String selectclassbygetfirstselectedoption(WebElement element)
	{
		Select selectelement = new Select(element);
		String selectedtext = selectelement.getFirstSelectedOption().getText();
		return selectedtext;
	}
	
	
	
	
	public String generateUniqueName(String baseName)
	{
		Random rand = new Random();
		int ranNum = rand.nextInt(100);
		return baseName+ranNum;
	}
	
	public String alertgettext()
	{
		Alert alert = driver.switchTo().alert();
		return alert.getText();
		
	}
	
	public void alertaccept()
	{
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}
	
	public String gettodaydate()
	{
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		return LocalDate.now().format(formatter);
				
	}
	
	public String parentwindowhandle()
	{
		String parentwindow = driver.getWindowHandle();
		return parentwindow;
	}
	
	public Set childwindowhandles()
	{
		Set<String> windows =driver.getWindowHandles();
		return windows;
	}
	
	public void switchtochildwindow(String childwindow)
	{
		driver.switchTo().window(childwindow);
	}
	
	public String switchtoparentwindow(String parentwindow)
	{
		driver.switchTo().window(parentwindow);
		return parentwindow;
	}
	
	
}
