package org.AquaMail;

import java.time.Duration;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.pageObjects.android.AccountLoginPage;
import org.AquaMail.pageObjects.android.AccountPage;
import org.AquaMail.pageObjects.android.AlmostDonePage;
import org.AquaMail.pageObjects.android.AppSettingsPage;
import org.AquaMail.pageObjects.android.GoPremScreen;
import org.AquaMail.pageObjects.android.LookAndFeelPage;
import org.AquaMail.pageObjects.android.ManageAccountsPage;
import org.AquaMail.pageObjects.android.MessageListPage;
import org.AquaMail.pageObjects.android.NavigationDrawer;
import org.AquaMail.pageObjects.android.OnboardingPage;
import org.AquaMail.pageObjects.android.OtherMailPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class OtherSetup extends BaseTest{
	
//	@BeforeMethod
//	public void preSetup() 
//	{
//		//start the test in EULA screen
//		((JavascriptExecutor) driver).executeScript("mobile: startActivity",
//				ImmutableMap.of("intent", "org.kman.AquaMail/org.kman.AquaMail.welcome.v2.WelcomeTermsActivity")); 
//	}

	@Test
	@Parameters({"username", "password"})
	public void otherMailLogin(String username, String password) throws Throwable
	
	{
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		eulaPage.appOpen();
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		OtherMailPage otherMailSetup = loginPage.OtherLogin();
		otherMailSetup.setEmailName(username);
		otherMailSetup.setPasswordName(password); 
		AlmostDonePage almostDone = otherMailSetup.nextButtonPressed();
		almostDone.setAccountName("AquaTestAOL");
		almostDone.saveButtonPressed();
		OnboardingPage onboardingPage = new OnboardingPage(driver);
		GoPremScreen goPremScreen = onboardingPage.skipButtonPressed();
		goPremScreen.goProCloseIconPressed();
		MessageListPage messageListPage = new MessageListPage(driver);
		messageListPage.postNotificationDeny();
		// adConsent can appear before or after helptip. problem2: can be or is not on focus(cannot interact with button)
		//messageListPage.adConsendAllowed(); ;
		messageListPage.helpTipsClosed();
		//messageListPage.waitForElementToAppear(messageListPage.folderName(), driver); // do not wait enough time
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("org.kman.AquaMail:id/account_folder_name_folder")), "text", "Inbox"));
		Thread.sleep(4000);
		Assert.assertEquals(messageListPage.getFolderNameText(), "Inbox");
	}

		@Test
	  	public void settingsSelection() throws Throwable{
	
	  MessageListPage messageList = new MessageListPage(driver);
	  NavigationDrawer navigationDrawer =  messageList.navigationButtonPressed();
	  AppSettingsPage settingsPage = navigationDrawer.settingIconPressed();
	  
	  LookAndFeelPage lookAndFeel = settingsPage.lookAndFeelSelected();
	  lookAndFeel.navigationDrawerPressed();
	  }
}

