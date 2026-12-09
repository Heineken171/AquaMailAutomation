package org.AquaMail.TestUtils;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.AquaMail.pageObjects.android.eulaPage;
import org.AquaMail.utils.AppiumUtils;
import org.AquaMail.utils.ConfigLoader;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BaseTest extends AppiumUtils {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public eulaPage eulaPage;

	@BeforeClass(alwaysRun=true)
	public void AppiumConfig() throws URISyntaxException, IOException
	{
		String ipAddress = ConfigLoader.get("ipAddress", "127.0.0.1");
		int port = ConfigLoader.getInt("port", 4723);
		
		service = createAppiumService(ipAddress, port);
		service.start();
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(ConfigLoader.get("AndroidDeviceName", "Android Device"));
		String udid = ConfigLoader.get("udid");
		if (udid != null && !udid.isBlank()) {
			options.setUdid(udid);
		}
		
		String chromedriver = ConfigLoader.get("chromedriverExecutable");
		if (chromedriver != null && !chromedriver.isBlank() && new File(chromedriver).exists()) {
			options.setChromedriverExecutable(chromedriver);
		}
		
		String appPath = ConfigLoader.resolveAppPath();
		if (appPath != null) {
			options.setApp(appPath);
		} else {
			options.setAppPackage(ConfigLoader.get("appPackage", "org.kman.AquaMail"));
			options.setAppActivity(ConfigLoader.get("appActivity", "org.kman.AquaMail.ui.AccountListActivity"));
		}

		// A fresh install opens WelcomeTermsActivity (EULA) instead of the launcher AccountListActivity
		options.setAppWaitActivity("org.kman.AquaMail.*");
		options.setAutoGrantPermissions(ConfigLoader.getBoolean("autoGrantPermissions", true));
		options.setNoReset(ConfigLoader.getBoolean("noReset", false));
		options.setNewCommandTimeout(Duration.ofSeconds(ConfigLoader.getInt("newCommandTimeout", 120)));
		options.setUiautomator2ServerLaunchTimeout(Duration.ofMillis(ConfigLoader.getInt("uiautomator2ServerLaunchTimeout", 60000)));
		options.setAdbExecTimeout(Duration.ofMillis(ConfigLoader.getInt("adbExecTimeout", 60000)));

		driver = new AndroidDriver(service.getUrl(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigLoader.getInt("implicitWaitSeconds", 10)));
		
		eulaPage = new eulaPage(driver);
		
	}	
		@AfterClass(alwaysRun=true)
		public void tearDown()
		{
		if (driver != null) {
			driver.quit();
		}
		if (service != null) {
			service.stop();
		}
		}
}
