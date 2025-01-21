package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MessageListSettingsPage extends AndroidActions {
	AndroidDriver driver;

	public MessageListSettingsPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	@AndroidFindBy(xpath="//android.widget.CheckedTextView[@text='Loaded messages']")
	private WebElement loadedMessagesOption;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement okButton;
	
	@AndroidFindBy(id="android:id/button2")
	private WebElement cancelButton;
	
	public void selectAllPressed()
	{
		selectElement("Visible messages");
	}
	
	public void loadedMessagesSelected()
	{
		loadedMessagesOption.click();
		okButton.click();
	}
	
}

