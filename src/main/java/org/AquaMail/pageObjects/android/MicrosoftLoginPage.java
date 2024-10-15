package org.AquaMail.pageObjects.android;

import java.time.Duration;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MicrosoftLoginPage extends AndroidActions {
	AndroidDriver driver;

	public MicrosoftLoginPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
			//@AndroidFindBy(xpath="//android.widget.EditText")
			@AndroidFindBy(id="i0116")
			private WebElement email;
			
			
			//@AndroidFindBy(xpath="//android.widget.EditText")
			@AndroidFindBy(id="i0118")
			private WebElement password;
			
			@AndroidFindBy(id="idSIButton9")
			private WebElement nextButton;
			
			
			public void setEmailName(String name) throws Throwable 
			{
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				try {
		            // Try to find the element
					WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated((By)email));
		            // If element is found and displayed, click on it
		            if (usernameField.isDisplayed()) {
		            	usernameField.clear();
		    			usernameField.sendKeys(name);
		    			driver.hideKeyboard();
		    			Thread.sleep(3000);		               
		            }
		        } catch (NoSuchElementException e) {
		        	System.out.println("Account is preselected. User should be on password screen");
		        	// If element is not found, exit the loop and move on
		        }
				email.sendKeys(name);
				driver.hideKeyboard();
			}
			
			public void setPassword(String pass) 
			{
				password.sendKeys(pass);
				driver.hideKeyboard();
			}
			
			public void nextButtonPressed() 
			{
				nextButton.click();
			}
}

