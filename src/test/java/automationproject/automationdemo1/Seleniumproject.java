package automationproject.automationdemo1;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Seleniumproject {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		
		WebElement hover=driver.findElement(By.xpath("//div[@class=\"main-nav\"]/ul/li[2]/a"));
		Actions act=new Actions(driver);
		act.moveToElement(hover).build().perform();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("fname")).sendKeys("Ramya");
		
		WebElement button=driver.findElement(By.xpath("//button[@id=\"idOfButton\"]"));
		button.click();
		
	    String text=driver.findElement(By.xpath("//div[@class=\"gb-container gb-container-9fcbb819\"]/child::div[1]/child::h1")).getText();
	    System.out.println("The title of the page is : "+text);
	    
	    WebElement doubleclickbutton=driver.findElement(By.xpath("//*[text()=\"Double-click to generate alert box\"]"));
	    act.doubleClick(doubleclickbutton).perform();
	    Alert al=driver.switchTo().alert();
	    al.accept();
	    
	    JavascriptExecutor js=(JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,700)");
	    
	    WebElement radio=driver.findElement(By.cssSelector("#male"));
	    radio.click();
	    
	    WebElement checkbox=driver.findElement(By.className("Automation"));
	    if(checkbox.isDisplayed())
	    {
	    	 if(checkbox.isEnabled())
	    	 {
	    		 if(!checkbox.isSelected())
	    		 {
	    			 checkbox.click();
	    		 }
	    		 else
	    		 {
	    			System.out.println("Already Selected"); 
	    		 }
	    	 }
	    }
	    
	    //Dropdown
	    WebElement dropdown=driver.findElement(By.id("testingDropdown"));
	    Select s1=new Select(dropdown);
        //s1.selectByIndex(1);
	    //s1.selectByValue("Manual");
	    s1.selectByVisibleText("Database Testing");
	    
	    WebElement alert=driver.findElement(By.xpath("//div[@class=\"inside-article\"]/child::div/child::div[2]/child::button"));
	    alert.click();
	    
	    Alert al1=driver.switchTo().alert();
	    al1.accept();
	    	
	    Thread.sleep(2000);
	    
	    WebElement confirm=driver.findElement(By.xpath("//button[text()=\"Generate Confirm Box\"]"));
	    confirm.click();
	    
	    Alert al2=driver.switchTo().alert();
	    //al2.accept();
	    al2.dismiss();
	    
	    Thread.sleep(2000);
	   
	    WebElement text1=driver.findElement(By.id("myImage"));
	    WebElement box=driver.findElement(By.cssSelector("#targetDiv"));
	    
	    act.dragAndDrop(text1, box).build().perform();
	    
	    
	    
	    
		
	}

}
