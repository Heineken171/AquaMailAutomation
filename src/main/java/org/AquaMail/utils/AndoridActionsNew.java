package org.AquaMail.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndoridActionsNew {
//AndroidDriver driver;
	
//	public  AndroidActions(AndroidDriver driver)
//	{
//		super();
//		this.driver = driver;
//	}
	
//	public void scrollToText(String text, AndroidDriver driver)
//	{
//		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
//	}
//	
//	public void selectElement(String elementName, AndroidDriver driver) 
//	{
//		scrollToText(elementName, driver);
//		driver.findElement(By.xpath("//android.widget.TextView[@text='"+elementName+"']")).click();
//	}
	
		public static void longPressAction(WebElement account, AndroidDriver driver)
	{
			((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", 
					ImmutableMap.of("elementId", ((RemoteWebElement)account).getId(), 
						"duration", 2000));
	}
	
	public void scrollToEndAction(AndroidDriver driver)
	{
		boolean canScrollMore;
		do
		{
		canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left", 100, "top", 100, "width", 200, "height", 200,
				"direction", "down",
				"percent", 3.0
				
				));
		}while(canScrollMore);
	}
	
	public void swipeAction(WebElement contactImage, String direction, AndroidDriver driver)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId", ((RemoteWebElement)contactImage),
				
				"direction", direction,
				"percent", 1
				));
	}
	
	public void scrollUpAction(AndroidDriver driver)
	{
		
		 ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left", 250, "top", 300, "width", 200, "height", 600,
				"direction", "up",
				"percent", 4.0
				
				));
		
	}
	
	
	public static void scrollDownAction(AndroidDriver driver)
	{
		
		 ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left", 250, "top", 300, "width", 200, "height", 600,
				"direction", "down",
				"percent", 3.0
				
				));
		
	}
}
