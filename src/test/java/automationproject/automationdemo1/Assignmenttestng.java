package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignmenttestng {
	WebDriver driver=new ChromeDriver();
	@Test
	public void page()
	{
	
	driver.manage().window().maximize();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
@Test(dependsOnMethods="page",priority=1)
	public void username()
	{
	    	WebElement username=driver.findElement(By.id("username"));
	     	username.sendKeys("student");
		}

		
	@Test(priority=2)

	public void password()
	{
	     	WebElement password=driver.findElement(By.xpath("//div[@id=\"form\"]/div[2]/input"));
	     	password.sendKeys("Password123");
		}
@Test(priority=3)
	public void submit()
	{
	     	WebElement button=driver.findElement(By.className("btn"));
	     	button.click();
	     	}

		
			

}
