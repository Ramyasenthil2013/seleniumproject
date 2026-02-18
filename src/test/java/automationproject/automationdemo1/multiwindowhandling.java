package automationproject.automationdemo1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiwindowhandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		String parentwindow=driver.getWindowHandle();
		WebElement w=driver.findElement(By.xpath("//button[@id=\"openwindow\"]"));
	    w.click();
	    Thread.sleep(2000);
	    
	    
	    Set<String> set=driver.getWindowHandles();
	    
	    for(String s:set)
	    {
	    	if(!s.equals(parentwindow))
	    	{
	    		driver.switchTo().window(s);
	    		System.out.println(driver.getTitle());
	    		Thread.sleep(2000);
	    		driver.close();
	    	}
	    }
	    driver.switchTo().window(parentwindow);
	    
	}

}
