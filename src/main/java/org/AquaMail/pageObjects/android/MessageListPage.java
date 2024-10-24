package org.AquaMail.pageObjects.android;

import org.AquaMail.utils.AndroidActions;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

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
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_folder_name_folder")
	private WebElement folderName;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/account_folder_name_account")
	private WebElement accountName;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/bb_item_image")
	private WebElement searchIcon;
	
	@AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='More options']")
	private WebElement moreOptionsMenu;
	
	@AndroidFindBy(accessibility="New message")
	private WebElement composeButton;
	
	@AndroidFindBy(id="org.kman.AquaMail:id/bb_action_bar_icon")
	private WebElement navigationButton;
	
	@AndroidFindBy(className="android.view.View[0]")
	private WebElement contactImage; //Can't locate an element by this strategy: By.chained({AppiumBy.className: android.view.View[2]})
	
	@AndroidFindBy(xpath="//org.kman.AquaMail.view.AbsMessageListItemLayout[1]")
	public  WebElement message;
	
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
	
	public String messageStatusByIndex() 
	{

		//WebElement firstMessage = driver.findElement(By.xpath("(//org.kman.AquaMail.view.AbsMessageListItemLayout)[1]"));
		//String messageStatus = firstMessage.getText();
		
		return message.getText();
		
	}
	
	public void contactImageSelectedByIndex() 
	{
		contactImage.click();
	}
	
	public void messageSelectedByIndex() 
	{
		longPressAction(message);
	}
	
	public void messageSwipeToUnreadByIndex()
	{
		swipeAction(message, "left");
	}
	
	public void messageListSwipeToRefresh() 
	{
		scrollUpAction();
	}
	
	public ComposePage goToComposeScreen() 
	{
		composeButton.click();
		return new ComposePage(driver);
	}
	
	public NavigationDrawer navigationButtonPressed() 
	{
		navigationButton.click();
		return new NavigationDrawer(driver);
	}
	
	public MoveToFolderPage messageMenuFolderIconPressed() 
	{
		messageMenuFolderIcon.click();
		return new MoveToFolderPage(driver);
	}
	
	public void messageStared() 
	{
		messageMenuStarIcon.click();
	}
	
	public void helpTipsClosed() 
	{
		while (true) {
            try {
                // Try to find the element
                WebElement helpCloseButton = helpTip;
                
                // If element is found and displayed, click on it
                if (helpCloseButton.isDisplayed()) {
                    helpCloseButton.click();
                    System.out.println("Help close button clicked.");
                }
            } catch (NoSuchElementException e) {
                // If element is not found, exit the loop and move on
                System.out.println("Help close button not found, moving on.");
                break;
            }
        }
	}

}

