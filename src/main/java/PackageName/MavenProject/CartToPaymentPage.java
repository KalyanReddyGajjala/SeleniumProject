package PackageName.MavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartToPaymentPage 
{
	WebDriver driver;
	@FindBy(xpath="//span[@id='nav-cart-count']")
	WebElement cart;
	@FindBy(xpath="//span[@id='sc-buy-box-ptc-button']")
	WebElement ProccedPay;
	@FindBy(xpath="//span[@id='nav-checkout-cart-icon']")
	WebElement backToProceedToPay;
	
	public void cartItems()
	{
		cart.click();
	}
	public void proceedToPay()
	{
		ProccedPay.click();
	}
	public void backToProceedPay()
	{
		backToProceedToPay.click();
	}
	
	public CartToPaymentPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

}
