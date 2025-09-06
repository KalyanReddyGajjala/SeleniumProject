package PackageName.MavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home 
{
	WebDriver driver;
	@FindBy(xpath="//span[text()='Hello, sign in']")
	WebElement HoverOver;
	@FindBy(xpath="(//span[text()='Sign in'])[1]")
	WebElement Signin;
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	WebElement search;
	
	@FindBy(xpath="(//input[@type='submit'])[1]")
	WebElement searchSubmit;
	public void searchProduct()
	{
		search.sendKeys("shoe");
	}
	public void searchButton()
	{
		searchSubmit.click();
	}
	
	public void moveCursor(WebDriver driver)
	{
		
		Actions a1=new Actions(driver);
		a1.moveToElement(HoverOver).perform();
	}
	public void signIn()
	{
		Signin.click();
	}
	
	public  Home(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
