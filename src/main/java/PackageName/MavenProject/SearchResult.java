package PackageName.MavenProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResult
{
	WebDriver driver;
	
	
	
	@FindBy(xpath="//a[@class='a-link-normal s-no-outline']")
	List<WebElement> result; 
	
	
	
	public void clicOnFirstProduct()
	{
		result.get(0).click();
	}

	
	public SearchResult(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}

