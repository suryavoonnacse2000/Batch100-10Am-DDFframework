package Testing_Package;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base_Pacakage.Base_Class;

public class Execute_TestCases extends Base_Class {
	@Test
	
	public void mytestcases() throws InterruptedException, AWTException, IOException
	{
		Scripting s = new Scripting();
		s.login();
		//s.oneemployee();
		//s.oneexcelemployee();
		s.multipleexcelemployees();
		//s.editoneexcelemployee();
		//s.editmulexcelemployee();
		//s.deleteoneemp();
		//s.deletemulemp();
		//s.deletemulemp2();
	}
	
	  
}
