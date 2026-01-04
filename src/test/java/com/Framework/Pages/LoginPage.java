package com.Framework.Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {
	WebDriver driver;
	public  LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(how=How.ID,using = "usernameField")
	WebElement uname;
	
	@FindBy(how=How.ID,using = "passwordField")
	WebElement password;
	
	@FindBy(how=How.XPATH,using= "//button[normalize-space()='Login']")
	WebElement BtnLogin;
	
	public void logininHRM(String uName,String psd) {
		uname.sendKeys(uName);
		password.sendKeys(psd);
		BtnLogin.click();
	}
	 
}
