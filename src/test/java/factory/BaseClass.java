package factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseClass {

	// General Class Varibles object Initialization
	public AppiumDriverLocalService service;
	public AndroidDriver driver;
	public static Properties p; // properties class
	public Logger logger; // Log4j
//	private static final Logger logger = LogManager.getLogger(BaseClass.class);
	IOSDriver idriver;


	@BeforeClass(alwaysRun = true) // run irrespective of group
	public void setup() throws URISyntaxException, IOException {
		
		// *** Log4j setup ***
		logger = LogManager.getLogger(this.getClass());
		
		// Initailize the get properties method which will return properties file
		p = getProperties();

		// Get values using the returned p object
		String appName = p.getProperty("appName");
		String iosApp = p.getProperty("iosApp");
		String ipAddress = System.getProperty("ipAddress") != null ? System.getProperty("ipAddress")
				: p.getProperty("ipAddress"); // else use this paremeter if sys.getprop is = null i.e (!=null is false)
		String str_port = p.getProperty("port"); // parse string to int
		int port = Integer.parseInt(str_port);

		// ================ Define PATHS ================ \\
		String mainJSpath = System.getProperty("user.home")+"\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js";
		String deviceName = p.getProperty("deviceName");
		String chromeDriverPath = System.getProperty("user.dir")+p.getProperty("chromeDriverPath");
		String executionContext = p.getProperty("executionContext").toLowerCase();
		
		logger.info("chromeDriverPath : "+chromeDriverPath);
		logger.info("mainJSpath : "+mainJSpath);
		logger.info("deviceName : "+deviceName);

		// ================ Start Appium Server ================ \\
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File(mainJSpath))
				.withIPAddress(ipAddress)
				.usingPort(port)
//				.withArgument(() -> "--use-plugins", "chromedriver") // required to use chromedriver plugin
//			    .withArgument(() -> "--log-level", "debug") // see full logs
				.withTimeout(Duration.ofSeconds(90))
				.build();

		service.start(); // start appium server

		// ================ Define driver capabilities / options ================ \\    
	    if (executionContext.equalsIgnoreCase("android")) {
	    	String appApkPath = System.getProperty("user.dir") + "\\apps\\"+appName;
	    	logger.info("appApkPath : "+appApkPath);
	    	
	    	UiAutomator2Options options = new UiAutomator2Options();
			options.setDeviceName(deviceName);
			options.setPlatformName("Android");
			options.setApp(appApkPath);
			options.setChromedriverExecutable(chromeDriverPath);
		    options.setCapability("chromedriver_autodownload", false);
		    
			// ================ Initialize Android driver ================ \\
//			URL url = URI.create("http://127.0.0.1:4723").toURL();
			
//			driver = new AndroidDriver(url, options);
		    
//		    driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		    
		    driver = new AndroidDriver(service.getUrl(), options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    	
	    } else if (executionContext.equalsIgnoreCase("browser")) {
	    	
	    	UiAutomator2Options options = new UiAutomator2Options();
			options.setDeviceName(deviceName);
			options.setPlatformName("Android");
			options.setChromedriverExecutable(chromeDriverPath);
		    options.setCapability("chromedriver_autodownload", false);
		    options.setCapability("browserName", "chrome");
		    
		    driver = new AndroidDriver(service.getUrl(), options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
		} else if (executionContext.equalsIgnoreCase("ios")) {
			//
			String iosAppPath = System.getProperty("user.dir") + "\\apps\\"+iosApp;
	    	logger.info("iosAppPath : "+iosAppPath);
	    	String iosVersion = p.getProperty("iosVersion");
	    	logger.info("iosVersion : "+iosVersion);
			
	    	
	    	//
			XCUITestOptions options = new XCUITestOptions();
			options.setDeviceName(deviceName); // e.g iPhone 13 Pro
			options.setApp(iosAppPath);
			options.setPlatformVersion(iosVersion);
			options.setWdaLaunchTimeout(Duration.ofSeconds(90));
			
//			idriver = new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
			
			idriver = new IOSDriver(service.getUrl(), options);
			idriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
		} else {
			throw new IllegalArgumentException("Invalid executionContext: " + executionContext
					+ ". Expected 'hybrid' or 'browser'. \n Please check your properties file.");
		}
	    
	    logger.info("✅ Test Run has started 🎉");
	    
	    logger.info("🟢 Execution Context: " + executionContext);

	}

	@AfterClass(alwaysRun = true)
	public void teardown() {

		logger.info("✅ Test Run is completed 🎉");

		if (driver != null) {
			driver.quit();
		}

		if (service != null && service.isRunning()) {
			service.stop();
		}
	}

	// =============================== UTILITY METHODS ============================== //
	
	public Properties getProperties() throws IOException {

		if (p == null) {

			// Initialize Properties class
			p = new Properties();

			// Define the file path dynamically
			String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties";

			// Initialize FileInputStream and get properties file from the file path
			FileInputStream file = new FileInputStream(filePath);

			// Load properties file from FileInputStream
			p.load(file);

			// Close FileInputStream
			file.close();
		}

		// Return properties file object that was loaded
		return p;
	}
	
	public Logger getLogger() {

		// *** Log4j setup ***
		if (logger == null) {

			logger = LogManager.getLogger(BaseClass.class);
		}
		return logger;
	}

	// =================== DRIVER UTILS ============================= //
	public AndroidDriver getDriver() {

		return driver;
	}
	
	public IOSDriver getiDriver() {

		return idriver;
	}


	
	// =================== XXX UTILS ============================= //
	
	// =================== XXX UTILS ============================= //
	
	// =================== XXX UTILS ============================= //
	
}
