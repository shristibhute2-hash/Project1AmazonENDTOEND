package amzon_endTOend.amzon_endTOend;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;


@Listeners(ListnersLogic.class)
public class TestCase2_LoginToAmazon_Logout extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentailsLogout()
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSiginin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickContinue();
		loginpage.enteringPasspwrd();
		loginpage.clickSiginin();
		
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSignout();
		
		
		
		
		
		
		
	}

}
