package pageObjects;

import org.openqa.selenium.WebElement;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class IOSDemoPage extends BasePageIOS {

	public IOSDemoPage(IOSDriver driver) {
		super(driver);
	}

	// LOCATORS
	@iOSXCUITFindBy(accessibility="Alert Views")
	WebElement alertViews;

	// ACTION METHODS

	public void selectAlertViews() {
		
		alertViews.click();
	}
	
}

