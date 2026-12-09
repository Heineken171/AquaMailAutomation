package org.AquaMail;

import java.time.Duration;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.utils.ConfigLoader;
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
import org.testng.annotations.Optional;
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
	public void otherMailLogin(@Optional String username, @Optional String password) throws Throwable
	{
		String user = (username != null && !username.isBlank()) ? username : ConfigLoader.getRequired("other.username");
		String pass = (password != null && !password.isBlank()) ? password : ConfigLoader.getRequired("other.password");
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		eulaPage.appOpen();
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		OtherMailPage otherMailSetup = loginPage.OtherLogin();
		otherMailSetup.setEmailName(user);
		otherMailSetup.setPasswordName(pass); 
		AlmostDonePage almostDone = otherMailSetup.nextButtonPressed();
		almostDone.setAccountName("AquaTestAOL");
		almostDone.saveButtonPressed();
		MessageListPage messageListPage = new MessageListPage(driver);
		messageListPage.dismissOnboardingAndPopups();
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

