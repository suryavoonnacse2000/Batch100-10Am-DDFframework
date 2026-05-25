package Testing_Package;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Scripting extends Reused_methods{
	Actions a = new Actions(driver);
	public void login() throws IOException {
		driver.get(pro("url"));
		xp("xun").sendKeys(pro("un"));
		xp("xpwd").sendKeys(pro("pwd"));
		xp("xsub").click();
		ss("After Login");
	}	
	
	public void oneemployee() throws InterruptedException, AWTException
	{
		t(2);
		a.moveToElement(xp("xpim")).perform();
		t(1);
		xp("XADD").click();
		driver.switchTo().frame(xp("XFRAME"));
		t(1);
		xp("XID").clear();
		t(1);
		xp("XID").sendKeys(pro("id"));
		t(1);
		xp("XLAST").sendKeys(pro("LT"));
		t(1);
		xp("XFIRST").sendKeys(pro("FT"));
		t(1);
		xp("XMID").sendKeys(pro("MN"));
		t(1);
		xp("XNICK").sendKeys(pro("NN"));
		t(1);
        a.moveToElement(xp("XPHOTO")).click().perform();        Thread.sleep(1500);
        StringSelection ss = new StringSelection("C:\\Users\\surya\\OneDrive\\Pictures\\fivestar.jfif");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
        Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        t(2);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        xp("XSAVE").click();
        t(1);
        xp("XBACK").click();
        t(1);
	}
	
	public void oneexcelemployee() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\src\\data\\java\\Data_Pack\\adding employees data.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("Employee info");
		int eid = (int) sht.getRow(1).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		String emid = sht.getRow(1).getCell(2).getStringCellValue();
		String elast = sht.getRow(1).getCell(3).getStringCellValue();
		String enick = sht.getRow(1).getCell(4).getStringCellValue();
		
		t(2);
		a.moveToElement(xp("xpim")).perform();
		t(1);
		xp("XADD").click();
		driver.switchTo().frame(xp("XFRAME"));
		t(1);
		xp("XID").clear();
		t(1);
		xp("XID").sendKeys(String.valueOf(eid));
		t(1);
		xp("XLAST").sendKeys(elast);
		t(1);
		xp("XFIRST").sendKeys(efirst);
		t(1);
		xp("XMID").sendKeys(emid);
		t(1);
		xp("XNICK").sendKeys(enick);
		t(1);
        a.moveToElement(xp("XPHOTO")).click().perform();        Thread.sleep(1500);
        StringSelection ss = new StringSelection("C:\\Users\\surya\\OneDrive\\Pictures\\fivestar.jfif");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
        Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        t(2);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        xp("XSAVE").click();
        t(1);
        xp("XBACK").click();
        t(1);
	}
	
	public void multipleexcelemployees() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\src\\data\\java\\Data_Pack\\adding employees data.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("Employee info");
		for(int k =1;k<=sht.getLastRowNum();k++)
		{
		int eid = (int) sht.getRow(k).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(k).getCell(1).getStringCellValue();
		String emid = sht.getRow(k).getCell(2).getStringCellValue();
		String elast = sht.getRow(k).getCell(3).getStringCellValue();
		String enick = sht.getRow(k).getCell(4).getStringCellValue();
		t(2);
		a.moveToElement(xp("xpim")).perform();
		t(1);
		xp("XADD").click();
		driver.switchTo().frame(xp("XFRAME"));
		t(1);
		xp("XID").clear();
		t(1);
		xp("XID").sendKeys(String.valueOf(eid));
		t(1);
		xp("XLAST").sendKeys(elast);
		t(1);
		xp("XFIRST").sendKeys(efirst);
		t(1);
		xp("XMID").sendKeys(emid);
		t(1);
		xp("XNICK").sendKeys(enick);
		t(1);
        a.moveToElement(xp("XPHOTO")).click().perform();        Thread.sleep(1500);
        StringSelection ss = new StringSelection("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\employee photos\\"+ emid +".jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
        Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        t(2);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        t(2);
        ss(emid+"before save");
        xp("XSAVE").click();
        t(2);
        ss(emid+"after save");
        xp("XBACK").click();
        ss(emid+"after add");
        driver.switchTo().defaultContent();
        t(1);
		}
	}
	public void editoneexcelemployee() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\src\\data\\java\\Data_Pack\\adding employees data.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("Edit employee");
		//int eid = (int) sht.getRow(1).getCell(0).getNumericCellValue();
		//String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		String emid = sht.getRow(1).getCell(2).getStringCellValue();
		//String elast = sht.getRow(1).getCell(3).getStringCellValue();
		//String enick = sht.getRow(1).getCell(4).getStringCellValue();
		t(1);
		driver.switchTo().frame(xp("XFRAME"));
		t(1);
		driver.findElement(By.partialLinkText(emid)).click();
		t(2);
		driver.findElement(By.xpath("//input[@id='btnEditPers']")).click();	
		t(2);
		driver.findElement(By.xpath("//input[@name='txtEmpMiddleName']")).clear();	
		t(1);
		String emidu = sht.getRow(1).getCell(5).getStringCellValue();
		driver.findElement(By.xpath("//input[@name='txtEmpMiddleName']")).sendKeys(emidu);
		t(2);
		driver.findElement(By.xpath("//input[@id='btnEditPers']")).click();
		t(1);
		driver.findElement(By.xpath("//input[@class='backbutton']")).click();

	}
	
	public void editmulexcelemployee() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\surya\\eclipse-workspace-2025\\Batch10AM_Orange_HRM\\src\\data\\java\\Data_Pack\\adding employees data.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("Edit employee");
		t(1);
		driver.switchTo().frame(xp("XFRAME"));
		for(int k=1;k<=sht.getLastRowNum();k++)
		{
		String emid = sht.getRow(k).getCell(2).getStringCellValue();
		
		t(1);
		driver.findElement(By.partialLinkText(emid)).click();
		t(2);
		driver.findElement(By.xpath("//input[@id='btnEditPers']")).click();	
		t(2);
		driver.findElement(By.xpath("//input[@name='txtEmpMiddleName']")).clear();	
		t(1);
		String emidu = sht.getRow(k).getCell(5).getStringCellValue();
		driver.findElement(By.xpath("//input[@name='txtEmpMiddleName']")).sendKeys(emidu);
		t(2);
		driver.findElement(By.xpath("//input[@id='btnEditPers']")).click();
		t(1);
		driver.findElement(By.xpath("//input[@class='backbutton']")).click();
		}
	}
	
	public void deleteoneemp() throws InterruptedException, AWTException, IOException
	{
		
		driver.switchTo().frame(xp("XFRAME"));
		driver.findElement(By.xpath("//input[@value='0134']")).click();
		driver.findElement(By.xpath("//input[@onclick='returnDelete();']")).click();
	}
	
	public void deletemulemp() throws InterruptedException, AWTException, IOException
	{
		
		driver.switchTo().frame(xp("XFRAME"));
		driver.findElement(By.xpath("//input[@id='allCheck']")).click();
		driver.findElement(By.xpath("//input[@onclick='returnDelete();']")).click();
	}
	public void deletemulemp2() throws InterruptedException, AWTException, IOException
	{
		
		driver.switchTo().frame(xp("XFRAME"));
		List<WebElement> l = driver.findElements(By.xpath("//input[@name='chkLocID[]']"));
		for(int i = 0;i<l.size();i++)
		{
		l.get(i).click();
		}
		driver.findElement(By.xpath("//input[@onclick='returnDelete();']")).click();
	}
	
	

}
