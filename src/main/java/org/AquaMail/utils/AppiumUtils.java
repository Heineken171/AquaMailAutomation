package org.AquaMail.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumUtils {
	
	public List<HashMap<String, String>> getJasonData(String jsonFilePath) throws IOException{
		//System.getProperty("user.dir")+"\\src\\test\\java\\org\\AquaMail\\testData\\sendMessages.json"
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>(){
			
		});
		return data;
	}
	
	public AppiumDriverLocalService createAppiumService(String ipAddress, int port) {
		AppiumServiceBuilder builder = new AppiumServiceBuilder()
				.withIPAddress(ipAddress)
				.usingPort(port);
		String appiumJs = ConfigLoader.get("appiumJS");
		if (appiumJs != null && !appiumJs.isBlank()) {
			builder.withAppiumJS(new File(appiumJs));
		}
		return builder.build();
	}
	
	public void waitForElementToAppear(WebElement ele, AppiumDriver driver)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.attributeContains(ele, "text", null));
	}
	
	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException
	{
		File source = driver.getScreenshotAs(OutputType.FILE);
		String destinationFile = Paths.get(System.getProperty("user.dir"), "reports", testCaseName + ".png").toString();
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
		
	}

}
