package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AlmostDonePage extends AndroidActions {
	AndroidDriver driver;

	public AlmostDonePage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_button_save")
	private WebElement saveButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_button_back")
	private WebElement backButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_user_name")
	private WebElement accountName;
	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_finish_push_enabled")
	private WebElement enablePushCheckbox;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_finish_preload_attachments_wifi")
	private WebElement preloadAtachmentsCheckbox;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_setup_finish_preload_inlines_wifi")
	private WebElement preloadImagesCheckbox;
	
	public void setAccountName(String name) 
	{
		accountName.sendKeys(name);
		driver.hideKeyboard();
	}
	
	public void predefinedOptions(String option) // change "if"
	{
		if (option.contains("Enable Push mail, instant message delivery"))
			enablePushCheckbox.click();
		else
			preloadImagesCheckbox.click();
	}
	
	public void saveButtonPressed() 
	{
		saveButton.click();
	}
}

