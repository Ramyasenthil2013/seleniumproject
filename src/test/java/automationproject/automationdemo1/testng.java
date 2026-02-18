package automationproject.automationdemo1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class testng 
{

	@Parameters("browser")
	@Test
	
	void launch(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
			WebDriver driver=new ChromeDriver();
		}
		else
		{
			WebDriver driver=new FirefoxDriver();
			
		}
	}

}

