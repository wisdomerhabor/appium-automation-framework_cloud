package utilities;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.ios.IOSDriver;

public class IOSUtils extends AppiumUtils{

	// Create a constructor that will accept the driver object
	IOSDriver driver;

	public IOSUtils(IOSDriver driver) {
		
		super(driver); // parent constructor
		this.driver = driver; // Assign the driver object to our local class driver variable (this.driver)
	}

	public void touchAndHold(WebElement $el) { // IOS

		// Initailizing js executor for our script and casting our driver
		JavascriptExecutor js = ((JavascriptExecutor) driver);

		// First we will create a hash map of our script parameters instead of directly
		// passing immutable map
		Map<String, Object> params = new HashMap<>(); // Initializing a map of key(string) value (object)
		// Here we input the key : value data
		params.put("element", ((RemoteWebElement) $el).getId());
		params.put("duration", 5);

		// executing script
		js.executeScript("mobile:touchAndHold", params);
	}


	// =================== XXX UTILS ============================= //

	// =================== XXX UTILS ============================= //

}
