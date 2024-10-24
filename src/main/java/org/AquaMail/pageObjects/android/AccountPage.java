package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccountPage {

	AndroidDriver driver;
		
	public AccountPage(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}	
	
	@AndroidFindBy(id="android:id/icon")
	private WebElement deleteIcon;
	
	@AndroidFindBy(id="android:id/button1") 
	private WebElement confirmPopupOK;
	
	@AndroidFindBy(id="android:id/button2") 
	private WebElement confirmPopupCancel;
	
	public void deleteIconPressed() 
	{
		deleteIcon.click();
	}
	
	public AccountPage confirmPopupCancelPressed() 
	{
		confirmPopupCancel.click();
		return new AccountPage(driver);
	}
	public ManageAccountsPage confirmPopupOKPressed() 
	{
		confirmPopupOK.click();
		return new ManageAccountsPage(driver);
	}
	


}
