package org.AquaMail.TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.AquaMail.pageObjects.android.eulaPage;
import org.AquaMail.utils.AppiumUtils;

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
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\org\\AquaMail\\resorces\\data.properties");
		prop.load(fis);
		fis.close();
		String ipAddress = System.getProperty("ipAddress") != null ? System.getProperty("ipAddress") : prop.getProperty("ipAddress");
		//String ipAddress = prop.getProperty("ipAddress");
		String port = prop.getProperty("port");
		
		service = createAppiumService(ipAddress, Integer.parseInt(port));
		service.start();
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("AndroidDeviceName"));
		
		options.setChromedriverExecutable("C:\\Users\\robert.toshev\\chromedriver.exe");
		
		options.setApp(System.getProperty("user.dir")+"\\src\\test\\java\\org\\AquaMail\\resources\\AquaMail-market-1.49.0-399-stable-97a064568.apk");
		// A fresh install opens WelcomeTermsActivity (EULA) instead of the launcher AccountListActivity
		options.setAppWaitActivity("org.kman.AquaMail.*");

		driver = new AndroidDriver(service.getUrl(), options);
		
//		String currentActivity = driver.currentActivity();
//		if (currentActivity.equals("org.kman.AquaMail.welcome.v2.WelcomeTermsActivity")) {
//			eulaPage = new eulaPage(driver);
//		} else if (currentActivity.equals("org.kman.AquaMail.ui.AccountListActivity")) {
//			driver.pressKey(new KeyEvent(AndroidKey.BACK));
//		}
//		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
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
