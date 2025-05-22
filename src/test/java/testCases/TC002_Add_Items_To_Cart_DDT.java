package testCases;

import org.testng.Assert;
import org.testng.annotations.*;

import factory.BaseClass;
import pageObjects.*;

public class TC002_Add_Items_To_Cart_DDT extends BaseClass {
	
	@DataProvider(name = "formData")
	public Object[][] getformData() {
		// Initialize and return new 2D ([][]) object with key value pairs in curly braces
		return new Object[][] {
			{"Wisdom Erhabor","female","Australia"} // single iteration / single column
		};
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

		// Products Page - Add items to cart and go to cart
//		ProductsPage pp = new ProductsPage(driver);
		pp.addItemToCart_byIndex(0); // 1st item
		// the second element becomes first after as the first element text changes to
		// "ADDED TO CART"
		pp.addItemToCart_byIndex(0); // 2nd item now at index 0
		pp.goToCartPage();

		// Cart Page - Validate total sum of product
		// Firstly we wait until the next page is fully loaded
		CartPage cp = new CartPage(driver);
		boolean isCartPageVisible = cp.isCartPageVisible();
		Assert.assertEquals(isCartPageVisible, true);

		Double calcAmount = cp.getCalculatedProductsSum();
		Double displayedAmount = cp.getTotalAmountDisplayed();
		double delta = 0.01; // acceptable floating-point precision margin

		if (Math.abs(calcAmount - displayedAmount) < delta) {

			logger.info("✅ TEST PASSED : User was able to verify the total amount");
			Assert.assertTrue(true);
		} else {

			logger.error("❌ TEST FAILED : User was not able to verify the total amount");
			Assert.assertTrue(false);
		}
		;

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

}
