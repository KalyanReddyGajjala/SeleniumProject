package PackageName.MavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonLoginPage 
{
	WebDriver driver;
	@FindBy(name="email")
	WebElement Email;
	@FindBy(xpath="//input[@type='submit']")
	WebElement con;
	
	@FindBy(xpath="//input[@type='password']")
	WebElement pwd;
	@FindBy(id="signInSubmit")
	WebElement submit;
	
	public void useremail()
	{
		Email.sendKeys("6300950041");
	}
	public void continueButton()
	{
		con.click();
	}
	public void password()
	{
		pwd.sendKeys("K@lyan_2202");
	}
	public void submitButton()
	{
		submit.click();
	}
	
	public AmazonLoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

}
