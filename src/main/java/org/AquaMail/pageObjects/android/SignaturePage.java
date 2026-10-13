package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class SignaturePage {

	AndroidDriver driver;
		
	public SignaturePage(AndroidDriver driver)
	{
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}	
	
	@AndroidFindBy(id="aqm-editor")
	private WebElement inputField;
	
	@AndroidFindBy(id="android:id/button1") 
	private WebElement confirmPopupOK;
	
	@AndroidFindBy(id="android:id/button2") 
	private WebElement confirmPopupCancel;
	
	public void signatureSet(String emailSignature) 
	{
		inputField.sendKeys(emailSignature);
		driver.hideKeyboard();
	}
	
	
	
	public SignaturePage confirmPopupCancelPressed() 
	{
		confirmPopupCancel.click();
		return new SignaturePage(driver);
	}
	public ManageAccountsPage confirmPopupOKPressed() 
	{
		confirmPopupOK.click();
		return new ManageAccountsPage(driver);
	}
	


}
