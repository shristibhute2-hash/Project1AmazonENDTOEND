package amzon_endTOend.amzon_endTOend;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultpage 
{
	WebDriver driver;
	@FindBy(xpath="(//a[@class='a-link-normal s-no-outline'])[1]")
	WebElement product1st;

	public void clicking1stProduct()
	{
		product1st.click();
	
	}
	public SearchResultpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
