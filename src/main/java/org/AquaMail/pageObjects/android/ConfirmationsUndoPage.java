package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ConfirmationsUndoPage extends AndroidActions {
	AndroidDriver driver;

	public ConfirmationsUndoPage(AndroidDriver driver){
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	public void enableUndoPressed(){
		selectElement("Enable Undo");
	}
	
	public void movingToDeletePressed(){
		selectElement("Confirm moving to Deleted");
	}
	
}

