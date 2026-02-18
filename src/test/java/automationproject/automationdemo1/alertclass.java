package automationproject.automationdemo1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertclass {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.leafground.com/alert.xhtml");
		
		WebElement simple=driver.findElement(By.xpath("//button[@id=\"j_idt88:j_idt91\"]/span/following-sibling::span"));
		simple.click();
		
		Alert al1=driver.switchTo().alert();
		Thread.sleep(2000);
		al1.accept();
		
		Thread.sleep(2000);
		
		WebElement confirm=driver.findElement(By.xpath("//button[@id=\"j_idt88:j_idt93\"]/child::span/following-sibling::span"));
		confirm.click();
		
		
		Alert al=driver.switchTo().alert();
		Thread.sleep(2000);
		al.dismiss();
		
		Thread.sleep(2000);
		
		WebElement prompt=driver.findElement(By.xpath("//button[@id=\"j_idt88:j_idt104\"]/span/following-sibling::span"));
		prompt.click();
		
		Alert al2=driver.switchTo().alert();
		Thread.sleep(2000);
		al2.sendKeys("ramya");
		System.out.println(al2.getText());
		al2.accept();
		
		
	}

}
