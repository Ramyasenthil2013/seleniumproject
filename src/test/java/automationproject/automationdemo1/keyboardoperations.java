package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardoperations {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/contact/");
		
		WebElement first=driver.findElement(By.cssSelector("#wpforms-161-field_0"));
		Actions act=new Actions(driver);
		act.keyDown(Keys.SHIFT).sendKeys(first,"ramya").keyUp(Keys.SHIFT).perform();
		
		WebElement last=driver.findElement(By.cssSelector("input[id=\"wpforms-161-field_0-last\"]"));
		first.click();
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		last.click();
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}

}
