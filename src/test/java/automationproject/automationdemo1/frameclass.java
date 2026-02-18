package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frameclass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.leafground.com/frame.xhtml");
		
		WebElement frame1=driver.findElement(By.xpath("//iframe[@src=\"default.xhtml\"]"));
		driver.switchTo().frame(frame1);
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Click")).click();
		
		driver.switchTo().defaultContent();
		
		WebElement frame2=driver.findElement(By.xpath("//iframe[@src=\"page.xhtml\"]"));
		driver.switchTo().frame(frame2);
		WebElement frame3=driver.findElement(By.xpath("//iframe[@src=\"framebutton.xhtml\"]"));
		driver.switchTo().frame(frame3);
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Click")).click();
		
		driver.switchTo().defaultContent();
		
	}

}
