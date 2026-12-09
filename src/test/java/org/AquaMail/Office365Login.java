package org.AquaMail;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.utils.ConfigLoader;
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
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class Office365Login extends BaseTest{
	
	@Test
	@Parameters({"username", "password"})
	public void office365Login(@Optional String username, @Optional String password) throws Throwable
	{
		String user = (username != null && !username.isBlank()) ? username : ConfigLoader.getRequired("o365.username");
		String pass = (password != null && !password.isBlank()) ? password : ConfigLoader.getRequired("o365.password");
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		MicrosoftLoginPage microsoftLoginSteup = loginPage.Office365Login();
		Thread.sleep(2000);
		microsoftLoginSteup.setEmailName(user);
		microsoftLoginSteup.nextButtonPressed();
		Thread.sleep(2000);
		microsoftLoginSteup.setPassword(pass);
		microsoftLoginSteup.nextButtonPressed();
		
		AlmostDonePage almostDone = new AlmostDonePage(driver);
		almostDone.saveButtonPressed();
		
		MessageListPage messageListPage = new MessageListPage(driver);
		messageListPage.dismissOnboardingAndPopups();
	}
	
	@Test
  	public void testingCodeTest() throws Throwable{
		
		MessageListPage messageList = new MessageListPage(driver);
		messageList.starIconPressed();
  }
}

