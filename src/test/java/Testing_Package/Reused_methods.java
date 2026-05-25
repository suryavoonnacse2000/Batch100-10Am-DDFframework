package Testing_Package;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Reused_methods extends Execute_TestCases{
	public WebElement xp(String k)
	{
		return driver.findElement(By.xpath(obj.getProperty(k)));
	}
	public String pro(String z)
	{
		return obj.getProperty(z);
	}
	public void t(int r) throws InterruptedException
	{
		int h = 1000*r;
		Thread.sleep(h);
	}
	public void ss(String r) throws IOException 
	{
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File t = new File("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\Test Evidences\\"+ r +".jpg");
		FileHandler.copy(s, t);
	}
}
