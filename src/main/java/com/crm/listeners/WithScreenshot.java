package com.crm.listeners;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.internal.annotations.ITest;

import com.crm.BaseClass.HomePageBase;
import com.crm.JavaUtility.GenerateDateAndTime;
import com.crm.JavaUtility.GenerateDynamicData;

public class WithScreenshot extends HomePageBase implements ITestListener{
	
	@Override
	public void onTestStart(ITestResult result) {
		
		String name = result.getMethod().getMethodName();
		Reporter.log(name + "is onTestStart",true);
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name + "is onTestSuccess",true);
		
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		String name = result.getMethod().getMethodName();
		Reporter.log(name + "is onTestFailure",true);
		String dynamicName =GenerateDynamicData.nameWithDateAndTime(name);
		TakesScreenshot ts =(TakesScreenshot)driver;
		File  from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File (".\\src\\test\\resources\\Screenshot\\"+dynamicName+".png");
		
		try {
			FileHandler.copy(from, to);  //from openga selenium
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		 String name = result.getMethod().getMethodName();
		 Reporter.log(name + "is onTestSkipped",true);
	}
	
	@Override
	public void  onStart (ITestContext context) {
		Reporter.log("is onStart",true);
		
	}
	
	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("is onFinish",true);
	}
	
	
	

}
