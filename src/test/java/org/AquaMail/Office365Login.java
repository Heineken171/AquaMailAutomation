package org.AquaMail;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.pageObjects.android.AccountLoginPage;
import org.AquaMail.pageObjects.android.AlmostDonePage;
import org.AquaMail.pageObjects.android.GoPremScreen;
import org.AquaMail.pageObjects.android.MicrosoftLoginPage;
import org.AquaMail.pageObjects.android.OnboardingPage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Office365Login extends BaseTest{
	
	@Test
	@Parameters({"username", "password"})
	public void office365Login(String username, String password) throws Throwable
	
	{
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		MicrosoftLoginPage microsoftLoginSteup = loginPage.Office365Login();
		Thread.sleep(2000);
		microsoftLoginSteup.setEmailName(username);
		microsoftLoginSteup.nextButtonPressed();
		Thread.sleep(2000);
		microsoftLoginSteup.setPassword(password);
		microsoftLoginSteup.nextButtonPressed();
		
		AlmostDonePage almostDone = new AlmostDonePage(driver);
		almostDone.saveButtonPressed();
		
		OnboardingPage onboardingPage = new OnboardingPage(driver);
		GoPremScreen goPremScreen = onboardingPage.skipButtonPressed();
		goPremScreen.goProCloseIconPressed();

	}
}

