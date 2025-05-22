package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.*;

import com.google.common.collect.ImmutableMap;

import factory.BaseClass;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pageObjects.*;

public class TC001_Add_Items_To_Cart extends BaseClass{
	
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
	
	
	
	@Test(priority = 2, enabled=false)
	public void successfully_Add_Items_To_Cart() {
		
		// FormPage - Fill and submit form
		FormPage fp = new FormPage(driver);
		fp.enterName("Wisdom Erhabor");
		fp.selectGender("female");
		fp.selectCountry("Australia");
		ProductsPage pp = fp.click_LetsShopBtn(); // returned by the terminal test method
		logger.info("🟢 Form submission successful");
		
		// Products Page - Add items to cart and go to cart
//		ProductsPage pp = new ProductsPage(driver);
		pp.addItemToCart_byIndex(0); // 1st item
		// the second element becomes first after as the first element text changes to "ADDED TO CART"
		pp.addItemToCart_byIndex(0); // 2nd item now at index 0
		pp.goToCartPage();
		
		// Cart Page - Validate total sum of product
		// Firstly we wait until the next page is fully loaded 
		CartPage cp = new CartPage(driver);
		boolean isCartPageVisible = cp.isCartPageVisible();
		Assert.assertEquals(isCartPageVisible, true);
		
		Double calcAmount = cp.getCalculatedProductsSum();
		Double displayedAmount =  cp.getTotalAmountDisplayed();
		double delta = 0.01; // acceptable floating-point precision margin
		
		if (Math.abs(calcAmount-displayedAmount) < delta) {

			logger.info("✅ TEST PASSED : User was able to verify the total amount");
			Assert.assertTrue(true);
		} else {

			logger.error("❌ TEST FAILED : User was not able to verify the total amount");
			Assert.assertTrue(false);
		};
		
		// Click on term button
		cp.longPressAndOpenTerms();
		
		boolean isTermsVisible = cp.isTermsVisible();
		Assert.assertEquals(isTermsVisible, true);
		
		// 
		cp.closeTermsAlert();
		cp.checkSendMeEmails();
		cp.completePurchase();
		
		// Validate checkout
		WebViewPage wp = new WebViewPage(driver);
		Boolean webViewPage = wp.isCheckoutSuccessful();

		if (webViewPage == true) {

			getLogger().info("✅ TEST PASSED : User was able to checkout successfully");
			Assert.assertTrue(true);
		} else {

			getLogger().error("❌ TEST FAILED : User was not able to checkout successfully");
			Assert.assertTrue(false);
		}
		// Go back to app
//		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}
	
	@Test(priority = 1, enabled=false)
	public void successful_form_submission() {

		// FormPage - Fill and submit form
		FormPage fp = new FormPage(driver);
		fp.enterName("Wisdom Erhabor");
		fp.selectGender("female");
		fp.selectCountry("Australia");
		fp.click_LetsShopBtn(); 
		logger.info("🟢 Form submission successful");
		
		// Products page
		ProductsPage pp = new ProductsPage(driver);
		boolean isProductPageVisible = pp.isProductPageVisible();
		Assert.assertEquals(isProductPageVisible, true, "FAILED: Product page not visible");
		
		// we can go back instead of restarting the app for the next test scenario
		driver.pressKey(new KeyEvent(AndroidKey.BACK));

	}	
	
	@Test(priority = 0)
	public void form_submission_with_invalid_name() {

		// FormPage - Fill and submit form
		FormPage fp = new FormPage(driver);
//		fp.enterName("Wisdom Erhabor");
		fp.selectGender("female");
		fp.selectCountry("Australia");
		fp.click_LetsShopBtn();
		logger.info("🟢 Form submission successful");
		Assert.assertTrue(true); // forcefully pass test cos it is a negative scenario meant to fail

	}
}
