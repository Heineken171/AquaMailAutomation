package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ManageAccountsPage extends AndroidActions {
	AndroidDriver driver;

	public ManageAccountsPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	

	@AndroidFindBy(xpath="//android.widget.TextView[@text='Add an account']")
	private WebElement addAccount;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='mobisystemsrobert@gmail.com']")
	private WebElement accountName;
	
	
	public AccountLoginPage addAccountSelected() 
	{
		addAccount.click();
		return new AccountLoginPage(driver);
	}
	public AccountPage manageAccountSelected() 
	{
		accountName.click();
		return new AccountPage(driver);
	}



}

