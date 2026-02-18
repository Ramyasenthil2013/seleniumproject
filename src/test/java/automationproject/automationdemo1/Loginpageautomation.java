package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Loginpageautomation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
driver.manage().window().maximize();
driver.findElement(By.id("username")).sendKeys("student");
driver.findElement(By.name("password")).sendKeys("Password123");
driver.findElement(By.className("btn")).click();
String text=driver.findElement(By.tagName("h1")).getText();
System.out.println(text);

Thread.sleep(2000);
//driver.findElement(By.linkText("Log out")).click();
driver.findElement(By.partialLinkText("out")).click();

	}

}
