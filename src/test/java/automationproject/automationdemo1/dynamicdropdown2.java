package automationproject.automationdemo1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicdropdown2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        
		driver.findElement(By.id("autocomplete")).sendKeys("United");
		Thread.sleep(2000);
	    List<WebElement> li=driver.findElements(By.xpath("//div[@class=\"col-sm-8 right-align\"]/following-sibling::ul/li"));
	    for(WebElement wb:li)
	    {
	    	if(wb.getText().equalsIgnoreCase("united kingdom (UK)"))
	    	{
	    		wb.click();
	    	}
	    }
	}

}
