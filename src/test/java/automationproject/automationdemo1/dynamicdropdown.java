package automationproject.automationdemo1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicdropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        
		driver.findElement(By.id("autocomplete")).sendKeys("india");
		Thread.sleep(2000);
	    List<WebElement> li=driver.findElements(By.xpath("//ul[@id=\"ui-id-1\"]/li"));
		for(WebElement wb:li)
		{
			if(wb.getText().equalsIgnoreCase("india"))
			{
				wb.click();
				
			}
		}
		
	}

}
