package org.AquaMail.pageObjects.android;

import java.time.Duration;
import java.util.List;

import org.AquaMail.utils.AndroidActions;
import org.AquaMail.utils.PopupHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MessageListPage extends AndroidActions {
	AndroidDriver driver;

	public MessageListPage(AndroidDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="org.kman.AquaMail:id/help_close")
	private WebElement helpTip;
	
	@AndroidFindBy(xpath="(//android.widget.Toast)[1]") // FindBy initializes the WebElement at the time of creating the page object(there is no toast on page at this point)
	private WebElement toastMessage; 
	
	@AndroidFindBy(xpath="//android.widget.Button[@text='Consent']")
	private WebElement adConsentButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/post_notification_not_now")
	private WebElement postNotificationsDeny;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_folder_name_folder")
	private WebElement folderName;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_folder_name_account")
	private WebElement accountName;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/bb_item_image")
	private WebElement searchIcon;
	
	@AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='More options']")
	private WebElement moreOptionsMenu;
	
	@AndroidFindBy(accessibility="More options")
	private WebElement overflowMenu;
	
	@AndroidFindBy(accessibility="New message")
	private WebElement composeButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/message_list_side_action_text")
	private WebElement allMessagesSelected;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/bb_action_bar_icon")
	private WebElement navigationButton;
	
	@AndroidFindBy(className="android.view.View[0]")
	private WebElement contactImage; //Can't locate an element by this strategy: By.chained({AppiumBy.className: android.view.View[2]})
	
	@AndroidFindBy(xpath="//org.kman.AquaMail.view.AbsMessageListItemLayout[1]")
	private WebElement message;
	
	@AndroidFindBy(accessibility="Mark with stars")
	private WebElement messageMenuStarIcon;
	
	@AndroidFindBy(accessibility="Move to Deleted")
	private WebElement messageMenuDeleteIcon;
	
	@AndroidFindBy(accessibility="Mark unread")
	private WebElement messageMenuUnreadIcon;
	
	@AndroidFindBy(accessibility="Mark read")
	private WebElement messageMenuReadIcon;
	
	@AndroidFindBy(accessibility="Move to folder…")
	private WebElement messageMenuFolderIcon;
	
	@AndroidFindBy(id="android:id/alertTitle")
	private WebElement popupAlertTitle;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement popupAlertOKButton;
	
	@AndroidFindBy(id="android:id/button2")
	private WebElement popupAlerdCancelButton;
	
	
	
	public String messageStatusByIndex(){

		//WebElement firstMessage = driver.findElement(By.xpath("(//org.kman.AquaMail.view.AbsMessageListItemLayout)[1]"));
		//String messageStatus = firstMessage.getText();	
		return message.getText();	
	}
	
	public String getToastMessageText() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.pollingEvery(Duration.ofMillis(200));
	    try {
	        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//android.widget.Toast)[1]")));
	        return toast.getText();
	    } catch (TimeoutException e) {
	        throw new AssertionError("Toast message did not appear within 5s (on Android 11+ some devices/ROMs restrict UiAutomator2 Toast capture).", e);
	    }
	}
	
	public String getUndoMessageText() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    // Wait for the Toast message to appear and retrieve its text
	    WebElement undoMessage = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("android:id/text1")));
	    return undoMessage.getText();
	}
	
	public WebElement getMessage() {
		return this.message;
	}
	
	public void postNotificationDeny() {
		postNotificationsDeny.click();
	}
	
	public void contactImageSelectedByIndex() {
		contactImage.click();
	}
	
	public String getFolderNameText() {
		return folderName.getText();
	}
	
	public String popupAlertTitleText() {
		return popupAlertTitle.getText();	
	}
	
	public WebElement folderName() {
		return folderName();
	}
	
	public void popupAlertCancelButtonPresed() {
		popupAlerdCancelButton.click();
	}
	
	public void popupAlertOKButtonPressed() {
		popupAlertOKButton.click();
	}
	
	public void messageSelectedByIndex() {
		longPressAction(message);
	}
	
	public void messageSwipeToUnreadByIndex(){
		swipeAction(message, "left");
	}
	
	public void messageListSwipeToRefresh() {
		scrollUpAction();
	}
	
	public void starIconPressed() {
		tapOnCoordinates(1140, 320);
	}
	
	public ComposePage goToComposeScreen() 
	{
		composeButton.click();
		return new ComposePage(driver);
	}
	
	public NavigationDrawer navigationButtonPressed(){
		navigationButton.click();
		return new NavigationDrawer(driver);
	}
	
	public MoveToFolderPage messageMenuFolderIconPressed(){
		messageMenuFolderIcon.click();
		return new MoveToFolderPage(driver);
	}
	
	public void messageMenuDeleteIconPressed(){
		messageMenuDeleteIcon.click();
		//return new MoveToFolderPage(driver);
	}
	
	public void overlowMenuPressed(){
		overflowMenu.click();
	}
	
	public void overflowMenuSellectAllPressed(){
		selectElement("Select all");
	}
	
	public void messageStared(){
		messageMenuStarIcon.click();
	}
	
	public String allMessagesSelected(){
		return allMessagesSelected.getText();
	}
	
	/**
	 * Dismisses any optional onboarding, Go Pro, notification, ad-consent, or help-tip screens
	 * until the message list toolbar/folder header is ready.
	 */
	public List<String> dismissOnboardingAndPopups() {
		PopupHandler handler = new PopupHandler(driver);
		handler.waitUntilReadyWithPopupHandling(AppiumBy.id("org.kman.AquaMail:id/account_folder_name_folder"), 20);
		return handler.dismissKnownPopupsUntil(AppiumBy.id("org.kman.AquaMail:id/account_folder_name_folder"), 6);
	}

	public void adConsendAllowed() {
		new PopupHandler(driver).dismissKnownPopups(3);
	}
	
	public void helpTipsClosed(){
		new PopupHandler(driver).dismissKnownPopups(5);
	}

}

