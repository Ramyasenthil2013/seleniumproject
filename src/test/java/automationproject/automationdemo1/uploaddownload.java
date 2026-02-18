package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploaddownload {

	public static void main(String[] args) {
         WebDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("http://leafground.com/file.xhtml");
         
         WebElement upload=driver.findElement(By.id("j_idt88:j_idt89_input"));
         upload.sendKeys("D:\\automation\\automation project.png"
         		+ "");
         
         WebElement download=driver.findElement(By.xpath("//span[text()=\"Download\"]"));
         download.click();
         
	}

}
