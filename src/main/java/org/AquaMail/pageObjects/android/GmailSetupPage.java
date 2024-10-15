package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class GmailSetupPage {
	AndroidDriver driver;

	public  GmailSetupPage(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="org.kman.AquaMail:id/perm_help_grant")
	private WebElement permitionGrantedButton;
	
	@AndroidFindBy(id="com.android.permissioncontroller:id/permission_allow_button")
	private WebElement devicePermitionToContactAllow;
	
	@AndroidFindBy(id="com.android.permissioncontroller:id/permission_deny_button")
	private WebElement devicePermitionToContactDeny;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_button_next")
	private WebElement nextButton;
	
	
	  public void permitionToContact(String option) 
	  {
		  if (option.contains("Allow"))
	  devicePermitionToContactAllow.click(); 
		  else
	  devicePermitionToContactDeny.click();
	  }
	
	
	public void permitionGrantedButtonPressed() 
	{
		permitionGrantedButton.click();
	}
	
	public AlmostDonePage nextButtonPressed() 
	{
		nextButton.click();
		return new AlmostDonePage(driver);
	}
}

