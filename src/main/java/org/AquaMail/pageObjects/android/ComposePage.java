package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ComposePage extends AndroidActions {
	AndroidDriver driver;

	public ComposePage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="org.kman.AquaMail:id/help_close")
	private WebElement helpTip;	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_subject")
	private WebElement autocompletePermition;	
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_to")
	private WebElement recepientField;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/new_message_subject")
	private WebElement subjectField;
	
	//@AndroidFindBy(id="aqm-editor") NOK
	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id='aqm-editor']")
	private WebElement messageBody;
	
	//@AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Send']") //accessibility id: Send
	@AndroidFindBy(accessibility="Send")
	private WebElement sendButton;
	
	public void recepientEmail(String email) 
	{
		recepientField.sendKeys(email);
		driver.hideKeyboard();
	}
	
	public void subject(String text) 
	{
		subjectField.sendKeys(text);
		driver.hideKeyboard();
	}
	
	public void messageText(String text) 
	{
		messageBody.sendKeys(text);
		driver.hideKeyboard();
	}
	
	public void helpTipClosed() 
	{
		
		try {	
			WebElement heplToast = driver.findElement(By.xpath("//android.widget.TextView[@text='New fonts available!']"));
			if (heplToast.isDisplayed()) {
				driver.pressKey(new KeyEvent(AndroidKey.BACK));
				System.out.println("Help close button clicked.");
			}
			
			
			}catch (NoSuchElementException e) {
	        // Handle case where the element is not found or visible
	        System.out.println("Help close button not found or not visible.");
	        }
		
		while (true) {
            try {
                // Try to find the element
                WebElement helpCloseButton = helpTip;
                
                // If element is found and displayed, click on it
                if (helpCloseButton.isDisplayed()) {
                    helpCloseButton.click();
                    System.out.println("Help close button clicked.");
                }
            } catch (NoSuchElementException e) {
                // If element is not found, exit the loop and move on
                System.out.println("Help close button not found, moving on.");
                break;
            }
        }
	}
	
	public MessageListPage sendMessage() 
	{
		sendButton.click();
		return new MessageListPage(driver);
	}

}

