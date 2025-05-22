package utilities;

import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.JavascriptExecutor;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;

public class AndroidUtils extends AppiumUtils{

	// Create a constructor that will accept the driver object
	// We can't use the default constructor here
	AndroidDriver driver;

	public AndroidUtils(AndroidDriver driver) {
		
		super(driver); // inherit the parent constructor
		this.driver = driver; // Assign the driver object to our local class driver variable (this.driver)
	}



	// =================== Context UTILS ============================= //

	public void switchToWebViewContext() throws Exception {
		long startTime = System.currentTimeMillis();
		long timeout = 30000; // Timeout in milliseconds (10 seconds)

		try {
			Set<String> contextHandles = driver.getContextHandles();
			logger.info("Context Handles: " + contextHandles);
			logger.info("Context Count: " + contextHandles.size());

			boolean isContextSwitched = false;

			for (String contextName : contextHandles) {
				logger.info("Inspecting Context: " + contextName);
				if (contextName.contains("WEBVIEW")) {
					driver.context(contextName);
					logger.info("🔄 Switched to WEBVIEW context: " + contextName);
					isContextSwitched = true;
					break;
				}
			}

			if (!isContextSwitched) {
				logger.warn("⚠️ No WEBVIEW context found.");
			}

			// Check if timeout exceeded
			if (System.currentTimeMillis() - startTime > timeout) { // if time elaspsed is greater than timeout
				throw new TimeoutException("Timeout exceeded while switching to WEBVIEW context.");
			}
		} catch (Exception e) {
			logger.error("❌ Error occurred while switching to WEBVIEW context: " + e.getMessage());
			throw e; // Re-throw the exception to be handled further up the call stack
		}
	}

	public void switchToNativeContext() throws Exception {
		long startTime = System.currentTimeMillis();
		long timeout = 30000; // Timeout in milliseconds (10 seconds)

		try {
			driver.context("NATIVE_APP");
			logger.info("🔄 Switched back to NATIVE_APP context");

			// Check if timeout exceeded
			if (System.currentTimeMillis() - startTime > timeout) {
				throw new TimeoutException("Timeout exceeded while switching to NATIVE_APP context.");
			}
		} catch (Exception e) {
			logger.error("❌ Error occurred while switching to NATIVE_APP context: " + e.getMessage());
			throw e; // Re-throw the exception to be handled further up the call stack
		}
	}
	

	public Object setActivity(String packageName, String activityName) {
		logger.info("🚧 Restarting app before test");

		// Stop the app first to reset any navigation stack
		driver.terminateApp(packageName);
		
		String packageNactivityName = packageName+"/"+activityName;

		// Restart the splash or home activity // SplashActivity = MainActivity
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return js.executeScript("mobile: startActivity", ImmutableMap.of("intent", packageNactivityName));
		// return js executor object
	}
	
	// =================== XXX UTILS ============================= //

	// =================== XXX UTILS ============================= //

}
