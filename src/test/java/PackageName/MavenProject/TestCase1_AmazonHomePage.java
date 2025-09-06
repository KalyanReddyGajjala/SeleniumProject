package PackageName.MavenProject;

import org.testng.annotations.Test;

public class TestCase1_AmazonHomePage extends AmazonBaseClass
{
	
	@Test
	public void homePage()
	{
		
		
		Home h1=new Home(driver);
		h1.moveCursor(driver);
		h1.signIn();
		
		
	}

}
