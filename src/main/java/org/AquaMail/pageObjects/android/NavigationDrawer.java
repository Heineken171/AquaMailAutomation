package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class NavigationDrawer extends AndroidActions {
	AndroidDriver driver;

	public NavigationDrawer(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	

	@AndroidFindBy(id="org.kman.AquaMail:id/nav_drawer_settings_top_ic")
	private WebElement settingsIcon;	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/nav_drawer_add_account_ic")
	private WebElement addAcountIcon;	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_to")
	private WebElement recepientField;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_subject")
	private WebElement subjectField;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_body_web")
	private WebElement messageBody;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Inbox']")
	private WebElement inboxFolder;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Drafts']")
	private WebElement draftsFolder;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Sent']")
	private WebElement sentFolder;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Deleted']")
	private WebElement deletedFolder;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Manage accounts…']")
	private WebElement manageAccount;
	
	
	
	public void sentFolderOpened() 
	{
		sentFolder.click();
	}
	
	public void deletedFolderOpened() 
	{
		deletedFolder.click();
	}
	
	public AppSettingsPage settingIconPressed() 
	{
		settingsIcon.click();
		return new AppSettingsPage(driver);
	}
	public ManageAccountsPage manageAccountSelected() 
	{
		manageAccount.click();
		return new ManageAccountsPage(driver);
	}



}

