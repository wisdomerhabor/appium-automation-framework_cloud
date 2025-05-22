package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.*;

import com.google.common.collect.ImmutableMap;

import factory.BaseClass;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pageObjects.*;

public class TC003_Add_Items_To_Cart_DDT_mutilple_iteration extends BaseClass {
	
	@DataProvider(name = "formData")
	public Object[][] getformData() {
		// Initialize and return new 2D ([][]) object with key value pairs in curly braces
		return new Object[][] {
			{"Wisdom Erhabor","female","Australia"}, // single iteration / with single row and 2 or more columns data
			{"Mr Erhabor","male","Argentina"}, // row 2 - iteration 2
			{"Mrs Erhabor","female","Australia"}
		};
	}
	
	// This before method is neccessary for multiple iterations or multiple test methods in a test class
	@BeforeMethod(alwaysRun = true)
	public void preTestMethod() {
		logger.info("🚧 Restarting app before test");

		// Stop the app first to reset any navigation stack
		driver.terminateApp("com.androidsample.generalstore");

//		// Restart the splash or home activity // SplashActivity = MainActivity
		String packageNactivityName = "com.androidsample.generalstore/com.androidsample.generalstore.SplashActivity";

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("mobile: startActivity", ImmutableMap.of("intent", packageNactivityName));
	}
	

	@Test(priority = 0, dataProvider="formData")
	public void successfully_Add_Items_To_Cart(String name, String gender, String country) {

		// FormPage - Fill and submit form
		FormPage fp = new FormPage(driver);
		fp.enterName(name);
		fp.selectGender(gender);
		fp.selectCountry(country);
		ProductsPage pp = fp.click_LetsShopBtn(); // returned by the terminal test method
		logger.info("🟢 Form submission successful");

		// Products page
		pp = new ProductsPage(driver);
		boolean isProductPageVisible = pp.isProductPageVisible();
		Assert.assertEquals(isProductPageVisible, true, "FAILED: Product page not visible");

		// we can go back instead of restarting the app for the next test scenario
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}

}
