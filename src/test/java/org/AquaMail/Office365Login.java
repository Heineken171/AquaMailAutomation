package org.AquaMail;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.pageObjects.android.AccountLoginPage;
import org.AquaMail.pageObjects.android.AlmostDonePage;
import org.AquaMail.pageObjects.android.AppSettingsPage;
import org.AquaMail.pageObjects.android.GoPremScreen;
import org.AquaMail.pageObjects.android.MessageListPage;
import org.AquaMail.pageObjects.android.MessageListSettingsPage;
import org.AquaMail.pageObjects.android.MicrosoftLoginPage;
import org.AquaMail.pageObjects.android.NavigationDrawer;
import org.AquaMail.pageObjects.android.OnboardingPage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class Office365Login extends BaseTest{
	
	@Test
	@Parameters({"username", "password"})
	public void office365Login(String username, String password) throws Throwable
	
	{
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		MicrosoftLoginPage microsoftLoginSteup = loginPage.Office365Login();
		Thread.sleep(2000);
		microsoftLoginSteup.setEmailName("dev2@mobisystems1.onmicrosoft.com");
		microsoftLoginSteup.nextButtonPressed();
		Thread.sleep(2000);
		microsoftLoginSteup.setPassword("Ohoboho2017");
		microsoftLoginSteup.nextButtonPressed();
		
		AlmostDonePage almostDone = new AlmostDonePage(driver);
		almostDone.saveButtonPressed();
		
		OnboardingPage onboardingPage = new OnboardingPage(driver);
		GoPremScreen goPremScreen = onboardingPage.skipButtonPressed();
		goPremScreen.goProCloseIconPressed();
		MessageListPage messageListPage = new MessageListPage(driver);
		messageListPage.postNotificationDeny();
		// adConsent can appear before or after helptip. problem2: can be or is not on focus(cannot interact with button)
		//messageListPage.adConsendAllowed(); 
		messageListPage.helpTipsClosed();

	}
	
	@Test
  	public void testingCodeTest() throws Throwable{
		
		MessageListPage messageList = new MessageListPage(driver);
		messageList.starIconPressed();
  }
}

