package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownclass {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		
		WebElement dropdown=driver.findElement(By.id("testingDropdown"));
		Select s1=new Select(dropdown);
		//s1.selectByIndex(1);
          //s1.selectByValue("Performance");
          s1.selectByVisibleText("Database Testing");
	
		

	}

}
