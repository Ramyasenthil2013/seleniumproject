package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathtechniques2class {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://artoftesting.com/samplesiteforselenium#");
	
	WebElement textbox=driver.findElement(By.xpath("//input[@name=\"firstName\"]"));
	textbox.sendKeys("firstname");
	
    Thread.sleep(2000);	
	
	WebElement button=driver.findElement(By.xpath("//button[text()=\"Submit\"]"));
	button.click();
	
	WebElement radio=driver.findElement(By.xpath("//div[@id=\"commonWebElements\"]/child::form[1]/child::input[2]"));
	radio.click();
	
	
	
}
}
