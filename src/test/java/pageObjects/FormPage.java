package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import utilities.AndroidUtils;

public class FormPage extends BasePage{

	public FormPage(AndroidDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	// Locators
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement txt_nameField;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	private WebElement chk_femaleOption;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")
	private WebElement chk_maleOption;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement dd_country;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement btn_LetsShop;
	
	
	// Action Methods
	public void enterName(String name) {
		
		txt_nameField.clear();
		txt_nameField.sendKeys(name);
		
		// hide the mobile keyboard after typing
		driver.hideKeyboard();
	}
	
	public void selectGender(String gender) {
		
		if (gender.contains("male")) {
			
			chk_maleOption.click();
			
		} else if (gender.contains("female")) {
			
			chk_femaleOption.click();
			
		} else {
			logger.info("❌ Invalid gender entered");
		}
	}
	
	public void selectCountry(String countryName) {
		
		dd_country.click();
		
		// use a reusualbe method from utils
		AndroidUtils au = new AndroidUtils(driver);
		au.scrollToText(countryName);
		
		// Click on element base on country inputted
		driver.findElement(By.
				xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
	
	}
	
	public ProductsPage click_LetsShopBtn() {
		
		btn_LetsShop.click();
		logger.info("🟢 Successfully submitted the form... Navigating to next page...");
		// instead of initialing the page object directing in our test class
		// return the next page object class object which we can then catch and save as a PO variable
		return new ProductsPage(driver);
	}
	
	public void setActivity() {
		
		au.setActivity("com.androidsample.generalstore", "com.androidsample.generalstore.SplashActivity");
	}
}
