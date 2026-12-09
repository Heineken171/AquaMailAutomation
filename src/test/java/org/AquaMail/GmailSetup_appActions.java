package org.AquaMail;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.AquaMail.TestUtils.BaseTest;
import org.AquaMail.pageObjects.android.AccountLoginPage;
import org.AquaMail.pageObjects.android.AccountPage;
import org.AquaMail.pageObjects.android.AlmostDonePage;
import org.AquaMail.pageObjects.android.AppSettingsPage;
import org.AquaMail.pageObjects.android.ComposePage;
import org.AquaMail.pageObjects.android.ConfirmationsUndoPage;
import org.AquaMail.pageObjects.android.GmailSetupPage;
import org.AquaMail.pageObjects.android.GoPremScreen;
import org.AquaMail.pageObjects.android.ManageAccountsPage;
import org.AquaMail.pageObjects.android.MessageListPage;
import org.AquaMail.pageObjects.android.MessageListSettingsPage;
import org.AquaMail.pageObjects.android.MoveToFolderPage;
import org.AquaMail.pageObjects.android.NavigationDrawer;
import org.AquaMail.pageObjects.android.OnboardingPage;
import org.AquaMail.pageObjects.android.SignaturePage;
import org.AquaMail.utils.AndoridActionsNew;
import org.AquaMail.utils.PopupHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class GmailSetup_appActions extends BaseTest {
	
	@BeforeMethod
	public void preSetup() 
	{
		//start the test in EULA screen
		//((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent", "org.kman.AquaMail/org.kman.AquaMail.welcome.v2.WelcomeTermsActivity")); 
	}
	//test are runed on alphabetic order
	//add dependsOnMethods={}
	//add @Test(priority = 2)

	@Test(priority = 1,groups= {"Smoke"})
	public void gmailLogin() throws Throwable{
		AccountLoginPage  loginPage =  eulaPage.AcceptEula();
		GmailSetupPage gmailSetup = loginPage.GmailLoginSelected();
		gmailSetup.permitionGrantedButtonPressed();
		gmailSetup.permitionToContact("Allow");
		AlmostDonePage almostDone = gmailSetup.nextButtonPressed();
		almostDone.setAccountName("Robert's Gmail");
		almostDone.saveButtonPressed();
		
		MessageListPage messageListPage = new MessageListPage(driver);
		messageListPage.dismissOnboardingAndPopups();
		
		Assert.assertEquals(messageListPage.getFolderNameText(), "Inbox");
		// end of login test
}

		@AfterMethod(alwaysRun = true)
		public void recoverToMessageList(ITestResult result) {
			if (driver == null || result.isSuccess()) {
				return;
			}
			String testName = result.getMethod().getMethodName();
			if ("gmailLogin".equals(testName) || "removeAccount".equals(testName)) {
				return;
			}
			PopupHandler handler = new PopupHandler(driver);
			By inboxHeader = AppiumBy.id("org.kman.AquaMail:id/account_folder_name_folder");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
			try {
				for (int i = 0; i < 4; i++) {
					handler.dismissKnownPopups(2);
					if (!driver.findElements(inboxHeader).isEmpty()) {
						break;
					}
					driver.pressKey(new KeyEvent(AndroidKey.BACK));
				}
			} catch (RuntimeException ignored) {
				// Best-effort recovery for subsequent tests
			} finally {
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			}
		}

		@Test(priority = 4)
		public void swipeToRefreshMessageList(){
			MessageListPage messageList = new MessageListPage(driver);
			messageList.messageListSwipeToRefresh();
			
			String toastMessageText = messageList.getToastMessageText();
			System.out.println(toastMessageText);
			Assert.assertTrue(toastMessageText.contains("sec"), "Unexpected toast text: " + toastMessageText);
		}
		
		//end of refresh folder
		@Test(priority = 3)
		public void swipeToUnread() throws Throwable {
		  
	  MessageListPage messageList = new MessageListPage(driver);
	  String oldState = messageList.messageStatusByIndex();
	  Thread.sleep(3000);
	  messageList.messageSwipeToUnreadByIndex();
	  Thread.sleep(2000);
	  String newState = messageList.messageStatusByIndex();
	  Assert.assertNotEquals(newState, oldState);
	  }
		
		@Test(priority = 6,groups= {"Smoke"})
	  	public void starUnstarMessage(){ // better to run as pro user
		  
	  MessageListPage messageList = new MessageListPage(driver);
	  String oldState = messageList.messageStatusByIndex();
	  messageList.starIconPressed();
	  String newState = messageList.messageStatusByIndex();
	  Assert.assertNotEquals(newState, oldState);
		  
		  }
	  
	  @Test(priority = 7,groups= {"Smoke"})
	  	public void moveToFolder() throws Throwable{  
		  
	  MessageListPage messageList = new MessageListPage(driver);
	  messageList.messageSelectedByIndex();
	 // AndoridActionsNew.longPressAction(messageList.getMessage(), driver); //more complex- harder to read/understand
	  Thread.sleep(3000);
	  MoveToFolderPage moveToFolder = messageList.messageMenuFolderIconPressed();
	  moveToFolder.OtherFolderSelected();
	  moveToFolder.iOSFolderSelected();
	  Thread.sleep(2000);
	  MessageListPage newMessageList = moveToFolder.OKSelected();
	  Assert.assertEquals(newMessageList.getUndoMessageText(), "1 message moved to iOS folder");
	  
	  }
	  
	  @Test(priority = 5, dataProvider = "getData")
	  	public void accountSignature(HashMap<String, String> input){
	  MessageListPage messageList = new MessageListPage(driver);
	  NavigationDrawer navigationDrawer =  messageList.navigationButtonPressed();
	  ManageAccountsPage manageAccountsPage = navigationDrawer.manageAccountSelected();
	  AccountPage account = manageAccountsPage.manageAccountSelected();
	  SignaturePage signaturePage = account.signaturePageSelected();
	  signaturePage.signatureSet(input.get("emailSignature"));
	 
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // go back to prev. screen - app settings- not reliable(too fast click)
	  driver.pressKey(new KeyEvent(AndroidKey.BACK));
	  driver.pressKey(new KeyEvent(AndroidKey.BACK));
	  Assert.assertEquals(account.signatureOptionSubtitleText(), "Click Here"); // end of test
	  driver.pressKey(new KeyEvent(AndroidKey.BACK));
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // deselect the messages to prepare for next TC
	  }
	  
	  @Test(priority = 10,groups= {"Smoke"})
	  	public void removeAccount(){	  
	  MessageListPage messageList = new MessageListPage(driver);
	  NavigationDrawer navigationDrawer =  messageList.navigationButtonPressed();
	  ManageAccountsPage manageAccountsPage = navigationDrawer.manageAccountSelected();
	  AccountPage account = manageAccountsPage.manageAccountSelected();
	  account.deleteIconPressed();
	  account.confirmPopupOKPressed();
	  }
	  
	 @Test(priority = 2, dataProvider = "getData")
	 	public void sendMessage(HashMap<String, String> input) throws Throwable{
		 
		MessageListPage messageList = new MessageListPage(driver);
		ComposePage composePage =  messageList.goToComposeScreen();
		composePage.helpTipClosed();
	//	composePage.fontTipClosed(); //help tips should be separate methods
		composePage.recepientEmail(input.get("name"));
		composePage.subject(input.get("subject"));
		composePage.messageText(input.get("message"));
		composePage.sendMessage();	
		Thread.sleep(4000);
	}
	 
	 @Test(priority = 5)
	  	public void selectAllLoadedMessages(){
		  
	  MessageListPage messageList = new MessageListPage(driver);
	  messageList.overlowMenuPressed();
	  messageList.overflowMenuSellectAllPressed();
	  String messagesSelected = messageList.allMessagesSelected();
	  Assert.assertNotEquals(messagesSelected, "50");
	  NavigationDrawer navigationDrawer = messageList.navigationButtonPressed();
	  AppSettingsPage appSettingsPage = navigationDrawer.settingIconPressed();
	  MessageListSettingsPage messageListSettingsPage = appSettingsPage.messageListSetting();
	  messageListSettingsPage.selectAllPressed();
	  messageListSettingsPage.loadedMessagesSelected();
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // go back to prev. screen - app settings- not reliable(too fast click)
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // go back to message list screen
	  messageList.overlowMenuPressed();
	  messageList.overflowMenuSellectAllPressed();
	  String messagesSelectedNew = messageList.allMessagesSelected();
	  Assert.assertEquals(messagesSelectedNew, "50"); // end of test
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // deselect the messages to prepare for next TC
	  }
	 
	 @Test(priority = 8)
	  	public void confirmMovingMessageToDelete(){
		 
	  MessageListPage messageList = new MessageListPage(driver);
	  NavigationDrawer navigationDrawer = messageList.navigationButtonPressed();
	  AppSettingsPage appSettingsPage = navigationDrawer.settingIconPressed();
	  ConfirmationsUndoPage confirmationUndoPage = appSettingsPage.confirmationsUndoSelected();
	  confirmationUndoPage.enableUndoPressed();
	 // confirmationUndoPage.movingToDeletePressed(); // confirm to delete is enabled by default 
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // go back to prev. screen - app settings
	  driver.pressKey(new KeyEvent(AndroidKey.BACK)); // go back to message list screen
	  messageList.messageSelectedByIndex();
	  messageList.messageMenuDeleteIconPressed();
	  Assert.assertEquals(messageList.popupAlertTitleText(), "Please confirm"); //end of test
	  messageList.popupAlertOKButtonPressed(); // delete the message(settup for next test)
	  }
	 
	 @DataProvider
	 public Object[][] getData() throws IOException
	 {
		 List<HashMap<String, String>> data = getJasonData(java.nio.file.Paths.get(System.getProperty("user.dir"), "src", "test", "java", "org", "AquaMail", "testData", "sendMessages.json").toString());
		 return new Object[][] { {data.get(0)},{data.get(1)}  };
	 }
	 
}


////////////////////////////////////////////////
//		@Test
//		public void GmailLoginActions() throws InterruptedException
//		{		
//			
//			
//			WebElement firstMessage = driver.findElement(By.xpath("(//org.kman.AquaMail.view.AbsMessageListItemLayout)[1]"));
//			String messageStatus = firstMessage.getText();
//		
//		swipeAction(firstMessage, "left");
//			
//		Assert.assertNotEquals(driver.findElement(By.xpath("(//org.kman.AquaMail.view.AbsMessageListItemLayout)[1]")).getText(), messageStatus);
//
//		
//		//end of read/unread message
//		
//			driver.findElement(By.xpath("(//org.kman.AquaMail.view.AbsMessageListItemLayout)[1]")).click();
//			try {	
//			WebElement heplToast = driver.findElement(By.id("org.kman.AquaMail:id/help_close"));
//			if (heplToast.isDisplayed()) {
//				heplToast.click();
//				System.out.println("Help close button clicked.");
//			}
//			
//			
//			}catch (NoSuchElementException e) {
//	        // Handle case where the element is not found or visible
//	        System.out.println("Help close button not found or not visible.");
//	        }
//			
//			WebElement bottomMenu = driver.findElement(By.id("org.kman.AquaMail:id/bottom_sheet_menu"));
//			swipeAction(bottomMenu, "up");
//			
//			WebElement elementToDrag = driver.findElement(By.xpath("//android.widget.TextView[@text='Move to Deleted']"));
//			
//			//WebElement elementToDrop = driver.findElement(By.xpath("//android.widget.TextView[@text='Forward']"));
//			
//			((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
//					"elementId", ((RemoteWebElement) elementToDrag).getId(),
//					"endX", 845,
//					"endY", 1971
//					));
//
//			Thread.sleep(3000); //drag and dropped the delete icon in bottom menu
//			//write the assert: icon should change index attribute
//			driver.findElement(By.xpath("//android.widget.TextView[@text='Move to Deleted']")).click(); // delete a message using bottom menu
//			//new test 
//			
//		//	((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent", "org.kman.AquaMail/org.kman.AquaMail.prefs.PrefsActivity$Material")); // start the app in current screen:settings
//			
//			Thread.sleep(3000);
//			
//		}
		

