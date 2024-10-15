package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AppSettingsPage extends AndroidActions {
	AndroidDriver driver;

	public AppSettingsPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Look and feel']")
	private WebElement lookAndFeel;
	
	public void lookAndFeelSelected() 
	{
		lookAndFeel.click();
	}
	
	public void settingSelection(String settingName) 
	{
		scrollToText(settingName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+settingName+"']")).click();
	}

}

