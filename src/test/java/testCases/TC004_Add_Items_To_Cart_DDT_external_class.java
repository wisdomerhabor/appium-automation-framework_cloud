package testCases;

import org.testng.Assert;
import org.testng.annotations.*;

import factory.BaseClass;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pageObjects.*;
import utilities.DataProviderUtils;

public class TC004_Add_Items_To_Cart_DDT_external_class extends BaseClass {
	
	// This before method is neccessary for multiple iterations or multiple test methods in a test class
	@BeforeMethod(alwaysRun = true)
	public void preTestMethod() {
		FormPage fp = new FormPage(driver);
		fp.setActivity();
	}
	

	@Test(priority = 0, dataProvider="ex_formData", dataProviderClass=DataProviderUtils.class)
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
