package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class AppiumUtils {
	
	AppiumDriver driver;// Parent driver class implemented by both andriod and ios driver
	Logger logger = LogManager.getLogger(this.getClass());
	public static Properties p; // properties class
	
	public AppiumUtils(AppiumDriver driver) {	
		this.driver = driver;
		// Initailize the get properties method which will return properties file
	}
	
	public static Properties getProperties() throws IOException {

		if (p == null) {
			//1. Define the file path dynamically
			String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties";
			
			//2. Initialize Properties class and File input stream
			p = new Properties();
			FileInputStream file = new FileInputStream(filePath);

			//3. Load and close the properties file from FileInputStream
			p.load(file);
			file.close();
		}

		//4. Return properties file object that was loaded
		return p;
	}
	
	// General utils methods for both IOS and Andriod
	public boolean isPageVisible(WebElement element) {
		try {
			// Wait explicitly for a stable element to be visible
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(element));

			// Fetch the element again to avoid stale reference
			return element.isDisplayed();

		} catch (StaleElementReferenceException e) {
			// Retry fetching the element if stale

			return element.isDisplayed();

		} catch (NoSuchElementException e) {
			// Retry fetching the element if not found
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(element));
			
			return element.isDisplayed();

		} catch (Exception e) {
			// Handle other general exception
			e.printStackTrace();
			return false;
		}
	}
	
	// =================== DATA PROVIDER UTILS ============================= //
	// json data provider util
	public static List<HashMap<String, String>> getJsonData(String jsonDataFile) throws IOException {

		// 1. Save json file in a variable
//		String jsonDataFile = "testData.json";
		File jsonFile = new File(System.getProperty("user.dir") + "\\testData\\" + jsonDataFile);

		// 2. Convert json file to json string
		String jsonString = FileUtils.readFileToString(jsonFile, StandardCharsets.UTF_8);

		// 3. Read and convert json string to hashmap
		// Initailize objectmapper from jackson databind
		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> dataMap = mapper.readValue(
				jsonString,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return dataMap; // return hashmap list
	}
	
	// =================== Screenshot UTILS ============================= //
	public String getScreenshot(AppiumDriver driver, String TestCaseName) throws IOException {
		try {
			// 1. Create custom timestamp and set the destination file path string
			String timestamp = new SimpleDateFormat("_yyyy.MM.dd_HH.mm.ss").format(new Date());
			String str_destinationFile = System.getProperty("user.dir") + "\\screenshots\\" + TestCaseName + timestamp
					+ ".png";

			// 2. Get the screenshot raw source file
			File sourceFile = driver.getScreenshotAs(OutputType.FILE);

			// 3. Copy the screenshotted source file as the new destination file
			FileUtils.copyFile(sourceFile, new File(str_destinationFile));
			logger.info("📁 Screenshot saved: " + str_destinationFile);

			return str_destinationFile; // ✅ Return the screenshot path

		} catch (Exception e) {
			logger.info("Failed to save screenshot: " + e.getMessage());
			return null; // ✅ Return null if screenshot saving fails
		}
	}
	
	// =================== GESTURES UTILS ============================= //
	public void tap(WebElement $el) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("mobile: clickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) $el).getId()));
	}

	public void longPress(WebElement $el) {

		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("mobile: longClickGesture", // script to perform on the arguments
				ImmutableMap.of( // key , value immutable/unchangable map
						"elementId", ((RemoteWebElement) $el).getId(), "duration", 5000));
	}

	public void scrollToEnd() {

		boolean canScrollMore;
		do {
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap
					.of("left", 100, "top", 100, "width", 200, "height", 200, "direction", "down", "percent", 1.0));
		} while (canScrollMore);
	}

	public WebElement scrollToText(String visibleText) {

		logger.info("🟢 Scrolling to element with text: " + visibleText);

		return driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"" + visibleText + "\"))"));

		// Usuage
//		    WebElement webViewElement = scrollToText("Enter_Text");
//		    webViewElement.click(); // to perform click
	}

	public void scrollIntoViewinBrowser(WebElement $el) {

		logger.info("🟢 Scrolling to element with text: " + $el.getText());

		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", $el);

//	    	js.executeScript("window.scrollBy(0, 300);"); // normal scroll
	}

	public void scrollToTextAndClick(String visibleText) {

		logger.info("🟢 Scrolling to element with text: " + visibleText);

		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"" + visibleText + "\"))")).click();
	}

	public void swipe(WebElement $el, String direction) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId", ((RemoteWebElement) $el).getId(),
				"direction", direction, "percent", 0.75));
	}

	public void dragAndDrop(WebElement $el, int endX, int endY) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("mobile: dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) $el).getId(), "endX", endX, "endY", endY));

	}

	public void openAppActivityScreen(String packageNactivityName) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("mobile: startActivity", ImmutableMap.of("intent", packageNactivityName));
	}

	// =================== WAIT UTILS ============================= //
	public WebElement waitForElementToBeVisible(WebElement element, int timeoutInSeconds) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.visibilityOf(element));
		
		return element;
	}

	public WebElement waitForElementToBeVisibleRefreshed(By locator, int timeoutInSeconds) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));
	}

	public void waitForElementToBeVisible(By locator, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void waitForElementToBeClickable(WebElement element, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitForElementToBeClickable(By locator, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public void waitForElementToBePresent(By locator, int timeoutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	// =================== OTHER UTILS ============================= //
	public Double parseAmount(String text, int startIndex) {
		try {
			
			return Double.parseDouble(text.substring(startIndex));
			
		} catch (Exception e) {
			logger.error("❌ Error parsing amount: " + text, e);
			return 0.0;
		}
	}
}
