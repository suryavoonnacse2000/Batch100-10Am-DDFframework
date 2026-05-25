package Base_Pacakage;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
public class Base_Class {
	public static WebDriver driver;
	public static Properties obj;
  @BeforeClass
  public void openbrowser() throws IOException {
	  System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\MyBrowser\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();

  FileInputStream f = new FileInputStream("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\src\\data\\java\\Data_Pack\\Input_Data");
  obj = new Properties();
  obj.load(f);
  String k = obj.getProperty("url");
  System.out.println(k);

  


  }
  @AfterMethod
  public void closebrowser() {
	  //driver.quit();
	  System.out.println("run successfully");
  }

  
}
