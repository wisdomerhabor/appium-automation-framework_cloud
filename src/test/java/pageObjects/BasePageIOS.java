package pageObjects;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.*;
import utilities.IOSUtils;
import io.appium.java_client.ios.IOSDriver;

public class BasePageIOS {
	
	Logger logger = LogManager.getLogger(this.getClass());
	IOSDriver driver; // Declare class driver variable
	IOSUtils iu; // Declare AndroidUtils as a class-level variable

	public BasePageIOS(IOSDriver driver) {

		if (driver == null) {
			logger.error("Driver is not initialized properly.");
			throw new IllegalStateException("Driver is not initialized.");
		}

		// store the driver object (from base class) passed in as this class driver
		this.driver = driver;

		// Initialize page factory
//		PageFactory.initElements(driver, this);
//		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		// searchContext: The driver that will be used to look up the elements
		// this means current class instance

		// Initialize IOSUtils and pass in driver after the driver is setup
		iu = new IOSUtils(driver);

		// Initialize page factory with timeout for element search
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
	}
}
