package automationproject.automationdemo1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchtab {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String parenttab=driver.getWindowHandle();
		
		driver.findElement(By.id("opentab")).click();
		Set<String> set=driver.getWindowHandles();
		
		for(String t:set)
		{
			if(!t.equals(parenttab))
			{
				driver.switchTo().window(t);
				System.out.println(driver.getTitle());
				
				driver.close();
			}
		}
		driver.switchTo().window(parenttab);
		
		
	}

}
