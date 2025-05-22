package pageObjects;

import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class WebViewPage extends BasePage{

	public WebViewPage(AndroidDriver driver) {
		super(driver);
	}
	

	// LOCATORS
	@AndroidFindBy(id = "com.androidsample.generalstore:id/webView")
	WebElement conf_WebViewPage;
	
	// ACTIONS
	public boolean isCheckoutSuccessful() {
		
		return au.isPageVisible(conf_WebViewPage);
	}

}
