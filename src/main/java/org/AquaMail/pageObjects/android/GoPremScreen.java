package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class GoPremScreen {
	AndroidDriver driver;

	public  GoPremScreen(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Yearly']")
	private WebElement yearlyOffer;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Monthly']")
	private WebElement monthlyOffer;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='CLOSE']")
	private WebElement goProButton;
	
	@AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[1]")
	private WebElement goProCloseIcon;
	
	@AndroidFindBy(xpath="//android.widget.Button[@resource-id='com.android.vending:id/0_resource_name_obfuscated']")
	private WebElement googleApproveSubscribeButton;

	public void goProCloseIconPressed() 
	{
		goProCloseIcon.click();
	}
	
	public void goProButtonIconPressed() 
	{
		goProButton.click();
	}
	
	public void yearlyPurchase() 
	{
		yearlyOffer.click();
	}
	
	public void monthlyPurchase() 
	{
		monthlyOffer.click();
	}
	
}

