package org.AquaMail;

import java.time.Duration;
import java.util.Set;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.pageObjects.android.AccountLoginPage;
import org.AquaMail.pageObjects.android.AlmostDonePage;
import org.AquaMail.pageObjects.android.GoPremScreen;
import org.AquaMail.pageObjects.android.MessageListPage;
import org.AquaMail.pageObjects.android.MicrosoftLoginPage;
import org.AquaMail.pageObjects.android.OnboardingPage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HotmailOutlookLogin extends BaseTest{
	
	@Test
	public void office365Login() throws Throwable
	
	{
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		MicrosoftLoginPage microsoftLoginSteup = loginPage.HotmailOutlookLogin();
		Thread.sleep(3000);
		Set<String> contexts = driver.getContextHandles();
		for (String contextName :contexts)
		{
			System.out.println(contextName);
		}
		
		driver.context("WEBVIEW_chrome");
		
//    	microsoftLoginSteup.setEmailName("mobisystemsrobert@hotmail.com");
//    	Thread.sleep(3000);
//    	microsoftLoginSteup.nextButtonPressed();
//		microsoftLoginSteup.setPassword("Jefflenosky");
//		microsoftLoginSteup.nextButtonPressed();		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
            // Try to find the element
			WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0116")));
			
            
            // If element is found and displayed, click on it
            if (usernameField.isDisplayed()) {
            	usernameField.clear();
    			usernameField.sendKeys("mobisystemsrobert@hotmail.com");
    			Thread.sleep(3000);
    			driver.findElement(By.id("idSIButton9")).click();
               
            }
        } catch (NoSuchElementException e) {
        	System.out.println("Account is preselected. User should be on password screen");
        	// If element is not found, exit the loop and move on
        }
		
		Thread.sleep(4000);
		driver.findElement(By.id("i0118")).sendKeys("Jefflenosky");
		driver.hideKeyboard();
		Thread.sleep(4000);
		driver.findElement(By.id("idSIButton9")).click();
		
		driver.context("NATIVE_APP");
		
		
		AlmostDonePage almostDone = new AlmostDonePage(driver);
		almostDone.saveButtonPressed();
		
		OnboardingPage onboardingPage = new OnboardingPage(driver);
		GoPremScreen goPremScreen = onboardingPage.skipButtonPressed();
		goPremScreen.goProCloseIconPressed();
		MessageListPage messageListPage = new MessageListPage(driver);

		driver.findElement(By.id("org.kman.AquaMail:id/post_notification_not_now")).click();
		messageListPage.helpTipsClosed();
		Thread.sleep(3000);
		
		WebElement Inbox_string = driver.findElement(By.id("org.kman.AquaMail:id/account_folder_name_folder"));
		String inbox = Inbox_string.getText();
		
		Assert.assertEquals(inbox, "Inbox");
		

	}
}

