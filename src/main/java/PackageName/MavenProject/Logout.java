package PackageName.MavenProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout 
{
	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement hover;
	@FindBy(xpath="//span[text()='Sign Out']")
	WebElement logout;
	
	public void hoverOver(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(hover).perform();
	}
	public void logoutFromAccount()
	{
		logout.click();
	}
	
	public Logout(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
