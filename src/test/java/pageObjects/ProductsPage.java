package pageObjects;

import java.util.List;

import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class ProductsPage extends BasePage{

	public ProductsPage(AndroidDriver driver) {
		super(driver);
	}
	
	// LOCATORS
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	List<WebElement> btn_addToCart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	WebElement btn_CartIcon;
	
	
	
	// ACTION METHODS
	public void addItemToCart_byIndex(int index) {
		
		btn_addToCart.get(index).click();
		logger.info("🟢 Clicked on 'Add to cart'");
	}
	
	public void goToCartPage() {
		
		btn_CartIcon.click();
		logger.info("🟢 Clicked on 'cart' icon");
	}
	
	public boolean isProductPageVisible() {
		
		return au.isPageVisible(btn_CartIcon);
	}
}
