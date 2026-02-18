package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class actionclass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://artoftesting.com/samplesiteforselenium");
         
		
		WebElement hover=driver.findElement(By.xpath("//ul[@id=\"menu-artoftestingmenu\"]/li[3]/a"));
		
		Actions act=new Actions(driver);
		act.moveToElement(hover).build().perform();
		
		Thread.sleep(3000);
		
		WebElement image=driver.findElement(By.xpath("//img[@id=\"myImage\"]"));
		WebElement box=driver.findElement(By.cssSelector("#targetDiv"));
		act.dragAndDrop(image,box).perform();
		
		Thread.sleep(3000);
		
		WebElement textbox=driver.findElement(By.cssSelector("input[id=\"fname\"]"));
		act.contextClick(textbox).perform();

		Thread.sleep(3000);
		
		WebElement doubleclick=driver.findElement(By.xpath("//button[@id=\"dblClkBtn\"]"));
		act.doubleClick(doubleclick).perform();
	}

}
