package utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListnersLogic implements ITestListener
{
	public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
Reporter.log("Test case is pass");
		
		TakesScreenshot ts=      (TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\suraj\\Desktop\\Screenshots\\Pass"+format()+".png");
		try 
		{
			FileHandler.copy(source, destination);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
Reporter.log("Test case is fail");
		
		TakesScreenshot ts=      (TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\suraj\\Desktop\\Screenshots\\Fail"+format()+".png");
		try 
		{
			FileHandler.copy(source, destination);
		} catch (IOException e) 
		{
			
			e.printStackTrace();
		}
		
	}
	public String format()
	{
		Date d1=new Date();
		Date d2=new Date(d1.getTime());
		String format1=d2.toString();
		String day=format1.substring(8, 10);
		String month=format1.substring(4, 7);
		String year=format1.substring(format1.length()-4);
		String hour=format1.substring(11,13);
		String minute=format1.substring(14,16);
		String seconds=format1.substring(17,19);
		String format2=day.concat(month).concat(year).concat(hour).concat(minute).concat(seconds);
		return format2;
	}
}
