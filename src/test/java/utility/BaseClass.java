package utility;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass extends ListnersLogic
{
	@Parameters("browser")
	@BeforeMethod
	public void launch(String name)
	{
		if(name.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		if(name.equals("edge"))
		{
			//driver=new EdgeDriver();
		}
		if(name.equals("firefox"))
		{
			//driver=new FirefoxDriver();

		}
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterMethod
	public void quit() throws InterruptedException
	{
		driver.quit();
	}
}
