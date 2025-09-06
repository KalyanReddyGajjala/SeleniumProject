package PackageName.MavenProject;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class AmazonBaseClass 
{
	WebDriver driver;
	@BeforeMethod
	public void launchBroswer()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.navigate().refresh();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); //20222 august -> 4.26, 4.27
	}
	@AfterMethod
	public void QuitBroswer()
	{
		driver.quit();
	}

}
