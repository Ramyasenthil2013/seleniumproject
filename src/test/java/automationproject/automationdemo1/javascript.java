package automationproject.automationdemo1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascript {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://artoftesting.com/samplesiteforselenium");

JavascriptExecutor js=(JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,800)");

WebElement element=driver.findElement(By.id("idOfButton"));
js.executeScript("arguments[0].click();", element);

WebElement text=driver.findElement(By.id("fname"));
js.executeScript("arguments[0].value='Ramya';", text);



	}

}
