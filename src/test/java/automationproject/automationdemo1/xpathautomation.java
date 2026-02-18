package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathautomation {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys("student");
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Password123");

		driver.findElement(By.xpath("//button[text()=\"Submit\"]")).click();
		
		
	}

}
