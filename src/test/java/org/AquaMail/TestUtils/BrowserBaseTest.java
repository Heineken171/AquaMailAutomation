package org.AquaMail.TestUtils;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.AquaMail.utils.AppiumUtils;
import org.AquaMail.utils.ConfigLoader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BrowserBaseTest extends AppiumUtils {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;

	@BeforeClass(alwaysRun=true)
	public void AppiumConfig() throws MalformedURLException, URISyntaxException, IOException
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
		options.setCapability("browserName", "Chrome");
		
		driver = new AndroidDriver(service.getUrl(), options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigLoader.getInt("implicitWaitSeconds", 10)));
		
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
