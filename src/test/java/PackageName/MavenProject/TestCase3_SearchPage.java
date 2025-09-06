package PackageName.MavenProject;


import org.testng.annotations.Test;

public class TestCase3_SearchPage extends AmazonBaseClass
{
	
	@Test
	public void SearchPage() throws InterruptedException
	{
		
		Home h1=new Home(driver);
		h1.moveCursor(driver);
		h1.signIn();
		
		
		AmazonLoginPage al=new AmazonLoginPage(driver);
		al.useremail();
		al.continueButton();
		Thread.sleep(3000);
		al.password();
		al.submitButton();
		
		h1.searchProduct();
		h1.searchButton();
		
		SearchResult sr=new SearchResult(driver);
		sr.clicOnFirstProduct();
		
		ProductPage pp=new ProductPage(driver);
		pp.addToCart();
		
	/*	SearchProduct s1=new SearchProduct(driver);
		s1.searchProduct();
		s1.searchButton();
		s1.addToCart();
		CartToPaymentPage c1=new CartToPaymentPage(driver);
		c1.cartItems();
		c1.proceedToPay();
		c1.backToProceedPay();
		Logout l1=new Logout(driver);
		Thread.sleep(4000);
		l1.hoverOver(driver);
		l1.logoutFromAccount();
		
		*/
	}

}
