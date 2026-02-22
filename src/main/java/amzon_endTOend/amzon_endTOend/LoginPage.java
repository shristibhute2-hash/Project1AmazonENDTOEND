package amzon_endTOend.amzon_endTOend;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	WebDriver driver;
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

		@FindBy(xpath="//input[@name='email']")
		WebElement username;
		
		@FindBy(xpath="//span[@id='continue']")
		WebElement continuebutton;
		
		@FindBy(xpath="//input[@name='password']")
		WebElement password;
		
		@FindBy(xpath="//input[@id='signInSubmit']")
		WebElement sigin;
		
		public void enteringUsername()
		{
			wait.until(ExpectedConditions.visibilityOf(username));
			username.sendKeys("9130007961");
		}public void clickContinue()
		{
			wait.until(ExpectedConditions.visibilityOf(continuebutton));
			continuebutton.click();
		}public void enteringPasspwrd()
		{
			wait.until(ExpectedConditions.visibilityOf(password));

			password.sendKeys("Ashish@2428");
		}
		public void clickSiginin()
		{
			wait.until(ExpectedConditions.visibilityOf(sigin));
			sigin.click();
		}
		public LoginPage(WebDriver driver)
		{	
			PageFactory.initElements(driver, this);
		}


}
