package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MoveToFolderPage {

	AndroidDriver driver;
		
	public MoveToFolderPage(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}	
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement OKButton;
	
	@AndroidFindBy(id="android:id/button2")
	private WebElement Cancel;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Other folders…']")
	private WebElement OtherFolder;
	

	@AndroidFindBy(xpath="//android.widget.TextView[@text='iOS folder']")
	private WebElement iOSFolder;
	
	
	public void OtherFolderSelected() 
	{
		OtherFolder.click();
	}
	
	public void iOSFolderSelected() 
	{
		iOSFolder.click();
	}
	
	public MessageListPage CancelSelected() 
	{
		OtherFolder.click();
		return new MessageListPage(driver);
	}
	
	public MessageListPage OKSelected() 
	{
		OKButton.click();
		return new MessageListPage(driver);
	}
	
	


}
