package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import utility.BrowserFactory;
import utility.ConfigDataProvider;
import utility.ExcelDataReader;
import utility.HelperScreenshots;

public class BaseClass {
public WebDriver driver;
public ExcelDataReader excel;
public ConfigDataProvider config;

@BeforeSuite
public void Setup() {
	excel=new ExcelDataReader();
	config = new ConfigDataProvider();
}
@BeforeClass
public void BrowserTest() {
	driver = BrowserFactory.BrowserOptions(driver, config.getBrowser(), config.getAppUrl());
}
@AfterClass
public void TearDown() {
	BrowserFactory.quitBrowser(driver);
}
@AfterMethod
public void tearDownMethod(ITestResult result) { //if faliure happens we take the screenshot
	if (result.getStatus()==ITestResult.FAILURE) {
		HelperScreenshots.capturedscreenshots(driver);
	}
}
}
