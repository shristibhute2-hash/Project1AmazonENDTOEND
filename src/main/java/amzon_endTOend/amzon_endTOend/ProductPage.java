package amzon_endTOend.amzon_endTOend;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage 
{
	WebDriver driver;
	@FindBy(id="add-to-cart-button")
	WebElement addtocart;

	public void addingProducttocart(WebDriver driver)
	{
	Set<String> ids=	driver.getWindowHandles();
	Iterator<String> parentchild=	ids.iterator();
	String parentid=	parentchild.next();
	String childid=	parentchild.next();
	driver.switchTo().window(childid);
		addtocart.click();
	
	}
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
