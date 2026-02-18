package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkboxhandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://artoftesting.com/samplesiteforselenium");

		WebElement checkbox=driver.findElement(By.className("Automation"));
		Thread.sleep(2000);
		if(checkbox.isDisplayed())
		{
			if(checkbox.isEnabled())
			{
				if(!checkbox.isSelected())
				{
					checkbox.click();
				}
				else
				{
					System.out.println("Already selected");
				}
				}
			}
		}
	}


