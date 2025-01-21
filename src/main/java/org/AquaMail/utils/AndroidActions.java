package org.AquaMail.utils;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;


public class AndroidActions extends AppiumUtils {
	
	AndroidDriver driver;
	
	public  AndroidActions(AndroidDriver driver){
		super();
		this.driver = driver;
	}
		public void longPressAction(WebElement account){
			
			((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", 
					ImmutableMap.of("elementId", ((RemoteWebElement)account).getId(), 
						"duration", 2000));
	}
	
	public void scrollToEndAction(){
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
	
//	public void scrollToText(String text)
//	{
//		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
//	}
	
//	public void scrollToText(String text) {
//	    // Using UiScrollable with custom configuration for better control
//	    try {
//	        String scrollableCommand = "new UiScrollable(new UiSelector().scrollable(true))"
//	                + ".setAsVerticalList()" // Ensures vertical scrolling
//	                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
//	        driver.findElement(AppiumBy.androidUIAutomator(scrollableCommand));
//	    } catch (Exception e) {
//	        System.out.println("Element not found: " + text + ". Scrolling might need fine-tuning.");
//	    }
//	}
	
	public void scrollToText(String text) {
	    // Temporarily reduce implicit wait
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

	    try {
	        // Check if the element is visible without scrolling
	        if (isElementVisible(By.xpath("//android.widget.TextView[@text='" + text + "']"))) {
	            return; // Element is visible; no need to scroll
	        }

	        // If not visible, restore implicit wait and perform scrolling
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        String scrollableCommand = "new UiScrollable(new UiSelector().scrollable(true))"
	                + ".setAsVerticalList()"
	                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
	        driver.findElement(AppiumBy.androidUIAutomator(scrollableCommand));
	    } catch (Exception e) {
	        System.out.println("Element not found after scrolling: " + text);
	    } finally {
	        // Restore default implicit wait
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }
	}

	// Helper method to check if an element is visible
	private boolean isElementVisible(By locator) {
	    try {
	        WebElement element = driver.findElement(locator);
	        return element.isDisplayed(); // Returns true if element is visible
	    } catch (Exception e) {
	        return false; // Element is not found
	    }
	}
	
	public void selectElement(String elementName) {
		
		scrollToText(elementName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+elementName+"']")).click();
	}
	
	public void swipeAction(WebElement contactImage, String direction){
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId", ((RemoteWebElement)contactImage),
				"direction", direction,
				"percent", 1
				));
	}
	
	public void scrollUpAction() {
		
		 ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left", 250, "top", 300, "width", 200, "height", 600,
				"direction", "up",
				"percent", 4.0
				
				));
		
	}
	
	public void scrollDownAction() {
		
		 ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left", 250, "top", 300, "width", 200, "height", 600,
				"direction", "down",
				"percent", 3.0
				
				));
		
	}
	
	public void tapOnCoordinates(int x, int y) {
	    // Create a PointerInput instance for touch input
	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

	    // Define a sequence of actions for the tap
	    Sequence tapSequence = new Sequence(finger, 0)
	            .addAction(finger.createPointerMove(Duration.ofMillis(0), Origin.viewport(), x, y)) // Move to coordinates
	            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())) // Press down
	            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())); // Release

	    // Perform the action sequence
	    driver.perform(Collections.singletonList(tapSequence));
	}


}
