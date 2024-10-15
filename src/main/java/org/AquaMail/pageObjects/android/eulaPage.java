package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class eulaPage {

AndroidDriver driver;
	
	public eulaPage(AndroidDriver driver)
	{
	
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/welcome_terms_get_started_container")
	private WebElement EULAbutton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/welcome_terms_accept_terms") // nok
	private WebElement TermsLink;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/welcome_terms_accept_terms") // nok
	private WebElement PrPolicyLink;
	
	//driver.findElement(AppiumBy.accessibilityId("Aqua Mail")).click();
	@AndroidFindBy(accessibility="Aqua Mail")
	private WebElement AppOpen;
	
	public AccountLoginPage AcceptEula() 
	{ 
		EULAbutton.click();
		return new AccountLoginPage(driver);
	}
	public void appOpen() 
	{
	AppOpen.click();
	}

}
