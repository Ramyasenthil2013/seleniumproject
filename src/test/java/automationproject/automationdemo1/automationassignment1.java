package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import net.bytebuddy.implementation.bytecode.Throw;

public class automationassignment1  {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		WebElement name=driver.findElement(By.xpath("//input[@id=\"username\"]"));
		name.sendKeys("rahulshettyacademy");
		
		WebElement password=driver.findElement(By.xpath("//form[@id=\"login-form\"]/child::div[3]/child::input"));
		password.sendKeys("Learning@830$3mK2");
		
		//WebElement radio=driver.findElement(By.xpath("//form[@id=\"login-form\"]/div[4]/child::div/child::label/span[2]"));
		//radio.click();
		
		WebElement radio1=driver.findElement(By.xpath("//form[@id=\"login-form\"]/div[4]/child::div/label[2]/span[2]"));
		radio1.click();
		
		Thread.sleep(2000);
		
		//WebElement button=driver.findElement(By.xpath("//button[@id=\"okayBtn\"]"));
		//button.click();
		
		WebElement button=driver.findElement(By.cssSelector("button[id=\"cancelBtn\"]"));
		button.click();
		
		
		
		
		WebElement dropdown=driver.findElement(By.xpath("//select[@class='form-control']"));
		Select s1=new Select(dropdown);
	
		
		//s1.selectByIndex(2);
		//s1.deselectByIndex(0);
		s1.selectByValue("teach");
		
		
		WebElement box=driver.findElement(By.cssSelector("#terms"));
		box.click();
		
		WebElement button2=driver.findElement(By.cssSelector("input#signInBtn"));
		button2.click();
		
		
		

	}

}
