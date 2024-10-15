package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class OtherMailPage {
AndroidDriver driver;
	
	public OtherMailPage(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}	
		
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_button_next")
	private WebElement nextButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_email")
	private WebElement email;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_password")
	private WebElement password;
	
	
	public void setEmailName(String name) 
	{
		email.sendKeys(name);
		driver.hideKeyboard();
	}
	
	public void setPasswordName(String pass) 
	{
		password.sendKeys(pass);
		driver.hideKeyboard();
	}
	
	public AlmostDonePage nextButtonPressed() 
	{
		nextButton.click();
		return new AlmostDonePage(driver);
	}

}

