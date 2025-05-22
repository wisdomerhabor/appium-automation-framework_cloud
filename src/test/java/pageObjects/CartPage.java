package pageObjects;

import java.util.List;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class CartPage extends BasePage {

	public CartPage(AndroidDriver driver) {
		super(driver);
	}

	// LOCATORS
	@AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
	WebElement conf_CartPage;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
	List<WebElement> list_ProductPrice;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
	WebElement totalPurchaseAmount;

	@AndroidFindBy(xpath = "//android.widget.CheckBox[@text='Send me e-mails on discounts related to selected products in future']")
	WebElement chk_SendMeEmails;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
	WebElement btn_Terms;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/alertTitle")
	WebElement conf_TermsAlert;

	@AndroidFindBy(id = "android:id/button1")
	WebElement btn_CloseTermsAlert;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	WebElement btn_CompletePurchase;

	// ACTION METHODS

	public boolean isCartPageVisible() {
		try {
			// Wait explicitly for a stable element to be visible (like toolbar title)
			au.waitForElementToBeVisible(conf_CartPage, 30);

			// Fetch the element again to avoid stale reference
			return conf_CartPage.isDisplayed();

		} catch (StaleElementReferenceException e) {
			// Retry fetching the element if stale

			return conf_CartPage.isDisplayed();

		} catch (Exception e) {
			// Handle other general exception
			return false;
		}
	}

	public List<WebElement> getProductPriceList() {

		return list_ProductPrice;
	}

	public double getCalculatedProductsSum() {

		int productPrice_Count = list_ProductPrice.size();

		double totalSum = 0;

		for (int i = 0; i < productPrice_Count; i++) {
			// retrieve current price as string
			String amountString = list_ProductPrice.get(i).getText(); // i.e $160.97
			// since we can't add two string we have to first remove the dollar sign at
			// index 0 of the string
			// by starting from index 1
			String truncated_amountString = amountString.substring(1); // i.e string 160.97
			// Next: convert string to numeric format e.g using double.parseDouble
			Double currentProductPrice = Double.parseDouble(truncated_amountString); // i.e numeric 160.97

//			Double d_currentProductPrice = Double.parseDouble(currentProductPrice.substring(1)); // i.e numeric 160.97

			// Next: create a new sum variable out the for loop with initial value 0
			// we will be adding to this on each iteration till we finish adding all the
			// price

			// new sum
//			totalSum = totalSum + currentProductPrice; // 160.97 + 0, 160.97 + 120.0
			totalSum += currentProductPrice;
		}
		logger.info("🟢 Total sum calculated is :=" +totalSum);
		return totalSum;
	}
	
	public Double getTotalAmountDisplayed() {
		
		String amountString = totalPurchaseAmount.getText();
//		Double formattedAmount = Double.parseDouble(amountString.substring(1)); // start from position 2 or index 1
		Double formattedAmount = au.parseAmount(amountString, 1);
		
		logger.info("🟢 Total amount displayed is :=" +formattedAmount);
		
		return formattedAmount;
	}
	
	public void checkSendMeEmails() {
		
		chk_SendMeEmails.click();
		logger.info("🟢 Clicked on 'Send Email' checkbox");
	}
	
	public void longPressAndOpenTerms() {

		au.longPress(btn_Terms);
		logger.info("🟢 Long clicked on 'Terms'");
	}
	
	public boolean isTermsVisible() {

		return au.isPageVisible(conf_TermsAlert);
	}
	
	public void closeTermsAlert() {

		btn_CloseTermsAlert.click();
		logger.info("🟢 Closed terms alert");
	}
	
	public void completePurchase() {

		btn_CompletePurchase.click();
		logger.info("🟢 Proceeded to complete the purchase");
	}
	
	
	
	
}

