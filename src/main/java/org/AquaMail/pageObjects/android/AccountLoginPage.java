package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.PopupHandler;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccountLoginPage {

	AndroidDriver driver;
		
	public AccountLoginPage(AndroidDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}	
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Gmail']")
	private WebElement Gmail;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Hotmail / Outlook / Live']") 
	private WebElement HotmailOutlook;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Yahoo']") 
	private WebElement Yahoo;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Office365']")
	private WebElement Office365;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Other mail']")
	private WebElement OtherMail;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Exchange mail']")
	private WebElement ExchangeMail;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Backup & Restore']")
	private WebElement BackupRestore;
	
	public GmailSetupPage GmailLoginSelected() 
	{
		new PopupHandler(driver).clickResilient(AppiumBy.xpath("//android.widget.TextView[@text='Gmail']"), 10);
		return new GmailSetupPage(driver);
	}
	public OtherMailPage OtherLogin() 
	{
		OtherMail.click();
		return new OtherMailPage(driver);
	}
	//public ExchangeMailSetupPage ExchangeMail() 
	//{
	//	ExchangeMail.click();
	//	return new ExchangeMailSetupPage(driver);
	//}
	
	public MicrosoftLoginPage Office365Login() 
	{
		Office365.click();
		return new MicrosoftLoginPage(driver);
	}
	
	public MicrosoftLoginPage HotmailOutlookLogin() 
	{
		HotmailOutlook.click();
		return new MicrosoftLoginPage(driver);
	}

	
	public void YahooLogin() 
	{
		Yahoo.click();
	//	return new GmailSetupPage(driver);
	}
	
	public void RestoreOption() 
	{
		BackupRestore.click();
	//	return new RestorepPage(driver);
	}


}
