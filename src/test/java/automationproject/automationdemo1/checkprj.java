package automationproject.automationdemo1;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;

public class checkprj {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.thescmsilk.in/");	

    
    
	
		WebElement furnish=driver.findElement(By.xpath("//span[text()=\"Home Furnishing\"]"));
		Actions act=new Actions(driver);
		act.moveToElement(furnish).build().perform();
	}
}
	
