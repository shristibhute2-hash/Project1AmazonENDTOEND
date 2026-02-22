package amzon_endTOend.amzon_endTOend;

import org.testng.annotations.Test;

import utility.BaseClass;
import utility.RetryLogic;

public class TestCase1_LoginToAmazon extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentails()
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSiginin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickContinue();
		loginpage.enteringPasspwrd();
		loginpage.clickSiginin();
	}
}
