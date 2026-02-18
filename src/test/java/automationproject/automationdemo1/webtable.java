package automationproject.automationdemo1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> li=driver.findElements(By.xpath("//table[@class=\"table-display\"]/tbody/tr[5]/td[2]"));
		
		for(WebElement w:li)
		{
			System.out.println(w.getText());
			
		}
		
	}

}
