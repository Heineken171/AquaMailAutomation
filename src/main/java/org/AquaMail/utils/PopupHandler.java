package org.AquaMail.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles optional/intermittent onboarding screens, upsell prompts, permission dialogs,
 * and help tooltips whose presence or order can vary between app versions and devices.
 */
public class PopupHandler {

	private final AndroidDriver driver;
	private final Map<String, By> knownPopups = new LinkedHashMap<>();

	public PopupHandler(AndroidDriver driver) {
		this.driver = driver;
		registerDefaultPopups();
	}

	private void registerDefaultPopups() {
		registerPopup("Onboarding Skip", AppiumBy.id("org.kman.AquaMail:id/welcome_intro_skip"));
		registerPopup("Go Pro Close Icon", AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[1]"));
		registerPopup("Go Pro CLOSE Button", AppiumBy.xpath("//android.widget.TextView[@text='CLOSE'] | //android.widget.Button[@text='CLOSE']"));
		registerPopup("Post Notifications Not Now", AppiumBy.id("org.kman.AquaMail:id/post_notification_not_now"));
		registerPopup("Runtime Permission Allow", AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button"));
		registerPopup("Ad Consent", AppiumBy.xpath("//android.widget.Button[@text='Consent' or @text='AGREE' or @text='Accept']"));
		registerPopup("Help Tip Close", AppiumBy.id("org.kman.AquaMail:id/help_close"));
		registerPopup("Optional Dialog Dismiss", AppiumBy.xpath("//android.widget.Button[@text='Not now' or @text='Later' or @text='No thanks' or @text='Skip']"));
	}

	public void registerPopup(String name, By locator) {
		knownPopups.put(name, locator);
	}

	/**
	 * Attempts to dismiss any currently visible known popups, up to maxRounds.
	 * Temporarily disables implicit wait so missing popups do not add 10s delays.
	 *
	 * @return list of popup names that were dismissed
	 */
	public List<String> dismissKnownPopups(int maxRounds) {
		return dismissKnownPopupsUntil(null, maxRounds);
	}

	/**
	 * Dismisses known popups until either no popup matches or targetLocator is visible.
	 */
	public List<String> dismissKnownPopupsUntil(By targetLocator, int maxRounds) {
		List<String> dismissed = new ArrayList<>();
		int defaultImplicitSec = ConfigLoader.getInt("implicitWaitSeconds", 10);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		try {
			for (int round = 0; round < maxRounds; round++) {
				if (targetLocator != null && isPresent(targetLocator)) {
					break;
				}
				boolean clickedAny = false;
				for (Map.Entry<String, By> entry : knownPopups.entrySet()) {
					if (tryClickIfVisible(entry.getValue())) {
						dismissed.add(entry.getKey());
						clickedAny = true;
						break;
					}
				}
				if (!clickedAny) {
					break;
				}
			}
		} finally {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(defaultImplicitSec));
		}
		return dismissed;
	}

	/**
	 * Waits up to timeoutSeconds for targetLocator to become visible, dismissing any known
	 * popups that appear while waiting.
	 */
	public WebElement waitUntilReadyWithPopupHandling(By targetLocator, int timeoutSeconds) {
		long deadline = System.currentTimeMillis() + (timeoutSeconds * 1000L);
		int defaultImplicitSec = ConfigLoader.getInt("implicitWaitSeconds", 10);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		try {
			while (System.currentTimeMillis() < deadline) {
				List<WebElement> found = driver.findElements(targetLocator);
				if (!found.isEmpty() && found.get(0).isDisplayed()) {
					return found.get(0);
				}
				for (Map.Entry<String, By> entry : knownPopups.entrySet()) {
					if (tryClickIfVisible(entry.getValue())) {
						break;
					}
				}
				try {
					Thread.sleep(300);
				} catch (InterruptedException ie) {
					Thread.currentThread().interrupt();
					break;
				}
			}
		} finally {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(defaultImplicitSec));
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator));
	}

	/**
	 * Clicks an element with explicit wait and one automatic retry on StaleElementReferenceException.
	 */
	public void clickResilient(By locator, int timeoutSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		} catch (StaleElementReferenceException e) {
			wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		}
	}

	private boolean isPresent(By locator) {
		try {
			List<WebElement> els = driver.findElements(locator);
			return !els.isEmpty() && els.get(0).isDisplayed();
		} catch (RuntimeException e) {
			return false;
		}
	}

	private boolean tryClickIfVisible(By locator) {
		try {
			List<WebElement> els = driver.findElements(locator);
			if (!els.isEmpty() && els.get(0).isDisplayed()) {
				els.get(0).click();
				return true;
			}
		} catch (RuntimeException ignored) {
			// Element disappeared or became stale between check and click; safe to continue.
		}
		return false;
	}
}
