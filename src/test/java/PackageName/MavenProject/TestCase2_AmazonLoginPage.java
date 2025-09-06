package PackageName.MavenProject;

import org.testng.annotations.Test;

public class TestCase2_AmazonLoginPage extends AmazonBaseClass
{
	
	@Test
	public void login() throws InterruptedException
	{
		
		Home h1=new Home(driver);
		h1.moveCursor(driver);
		h1.signIn();
		AmazonLoginPage al=new AmazonLoginPage(driver);
		al.useremail();
		Thread.sleep(3000);
		al.continueButton();
		al.password();
		al.submitButton();
	}

}
