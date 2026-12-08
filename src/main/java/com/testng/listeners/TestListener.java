package com.testng.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.testing.base.BaseTest_Salesforce;
import com.testing.utilities.ScreenshotUtility;



public class TestListener implements ITestListener {


	public void onStart(ITestContext context) {
		System.out.println("*** Test Suite " + context.getName() + " started ***");
	}

	public void onFinish(ITestContext context) {
		System.out.println(("*** Test Suite " + context.getName() + " ending ***"));
		ExtentTestManager.endTest();
		ExtentManager.getInstance().flush();
	}

	public void onTestStart(ITestResult result) {
		System.out.println(("*** Running test method " + result.getMethod().getMethodName() + "..."));
		ExtentTestManager.startTest(result.getMethod().getMethodName());
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("*** Executed " + result.getMethod().getMethodName() + " test successfully...");
		ExtentTestManager.getTest().log(Status.PASS, "Test passed");
	}

	public void onTestFailure(ITestResult result)
	{
		String methodName = result.getMethod().getMethodName();
	    System.out.println("*** Test execution " + methodName + " failed...");
	    ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());

	    Object currentClass = result.getInstance();
	    WebDriver driver = ((BaseTest_Salesforce) currentClass).getDriver();

	    if (driver != null) {
	        // 1. Save physical .jpg file to screenshots\ folder
	        new ScreenshotUtility().takescreenshot(driver, methodName);

	        // 2. Embed Base64 image directly inside Extent Spark Report for Jenkins
	        String base64Screenshot = ScreenshotUtility.getBase64Screenshot(driver);
	        ExtentTestManager.getTest().fail("Screenshot on Failure",
	            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
	    }
	
	    }

	public void onTestSkipped(ITestResult result) {
		System.out.println("*** Test " + result.getMethod().getMethodName() + " skipped...");
		ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("*** Test failed but within percentage % " + result.getMethod().getMethodName());
	}



}
