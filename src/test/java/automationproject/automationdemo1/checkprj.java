package automationproject.automationdemo1;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;

public class checkprj {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.thescmsilk.in/");	
			WebElement hover=driver.findElement(By.xpath("//div[@class=\"dropdown dropdown-toplinks\"]/button"));
			Actions act=new Actions(driver);
			act.moveToElement(hover).build().perform();
		
			
			@Then("User enters the customer details using data table")
			public void useraccount(DataTable datatable)
			{
				WebElement account=driver.findElement(By.xpath("//div[@class=\"dropdown dropdown-toplinks\"]/div/div/ul/li[3]/a"));
				account.click();
				List<Map<String,String>> list=datatable.asMaps();
				for(Map<String,String> u:list )
				{
					driver.findElement(By.id("firstname")).sendKeys(u.get("First"));
					 driver.findElement(By.id("lastname")).sendKeys(u.get("Last"));
					 driver.findElement(By.id("email_address")).sendKeys(u.get("Email"));
					 driver.findElement(By.id("phone")).sendKeys(u.get("Mobile"));
					 driver.findElement(By.id("password")).sendKeys(u.get("Password"));
					 driver.findElement(By.id("password-confirmation")).sendKeys(u.get("Confirm"));
				}
				
			}
			
			@Then("User checks the checkbox")
			public void submit()
			{
				WebElement button=driver.findElement(By.className("action btn btn-primary"));
				button.click();
		    }
					}


		
	}
	
}
-public void viewcart()
{
	String parentwindow=driver.getWindowHandle();
	WebElement cart1=driver.findElement(By.xpath("//div[@class=\"minicart-wrapper\"]/a"));
    cart1.click();
    Set<String> set=driver.getWindowHandles();
    for(String newwin:set)
    {
    	if(!newwin.equals(parentwindow))
    	{
    		driver.switchTo().window(newwin);
    		WebElement check=driver.findElement(By.id("User checkout the product"));
    	    check.click();
    	}
    }
