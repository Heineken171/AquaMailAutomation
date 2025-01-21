package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AppSettingsPage extends AndroidActions {
	AndroidDriver driver;

	public AppSettingsPage(AndroidDriver driver){
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	public LookAndFeelPage lookAndFeelSelected(){
		selectElement("Look and feel");
		return new LookAndFeelPage(driver);
	}
	
	public MessageListSettingsPage messageListSetting(){
		selectElement("Message list");
		return new MessageListSettingsPage(driver);
	}
	
	public MessageViewSettingsPage messageViewSetting(){
		selectElement("Message View");
		return new MessageViewSettingsPage(driver);
	}
	
	public ConfirmationsUndoPage confirmationsUndoSelected(){
		selectElement("Confirmations and undo");
		return new ConfirmationsUndoPage(driver);
	}

}

