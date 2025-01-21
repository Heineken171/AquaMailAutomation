package org.AquaMail.TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.AquaMail.utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BrowserBaseTest extends AppiumUtils {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;

	@BeforeClass
	public void AppiumConfig() throws MalformedURLException, URISyntaxException, IOException
	{
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\org\\AquaMail\\resorces\\data.properties");
				
		prop.load(fis);
		String ipAddress = prop.getProperty("ipAddress");
		String port = prop.getProperty("port");
		
		service = createAppiumService(ipAddress, Integer.parseInt(port));
		service.start();
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("22071212AG");
		options.setChromedriverExecutable("C:\\Users\\robert.toshev\\chromedriver.exe");
		options.setCapability("browserName", "Chrome");
		//options.setDeviceName("emulator-5554");
		
		driver = new AndroidDriver(service.getUrl(), options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}	
		@AfterClass
		public void tearDown()
		{
		driver.quit();
		service.stop();
		}
}
