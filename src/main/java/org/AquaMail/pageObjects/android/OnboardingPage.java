package org.AquaMail.pageObjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class OnboardingPage {
AndroidDriver driver;
	
	public OnboardingPage(AndroidDriver driver)
	{
	//	super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="org.kman.AquaMail:id/welcome_intro_skip")
	private WebElement skipButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/welcome_intro_next")
	private WebElement nextButton;
	

	public GoPremScreen skipButtonPressed() 
	{
		skipButton.click();
		return new GoPremScreen(driver);
	}

	
}

