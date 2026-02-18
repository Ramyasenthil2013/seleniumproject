package automationproject.automationdemo1;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.FileUtils;

import java.net.HttpURLConnection;




import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class Seleniumproject2 {

	
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		WebElement radio=driver.findElement(By.xpath("//div[@class=\"left-align\"]/fieldset/label[2]/input"));
		radio.click();
		
		driver.findElement(By.id("autocomplete")).sendKeys("united");
						
		Thread.sleep(2000);
	    List<WebElement> li=driver.findElements(By.xpath("//div[@class=\"col-sm-8 right-align\"]/following-sibling::ul/li"));
	    
	    for(WebElement wb:li)
	    {
	    	if(wb.getText().equalsIgnoreCase("united kingdom (UK)"))
	     	{
	    	     	wb.click();
	    	    }
	    }
	    
	    WebElement dropdown=driver.findElement(By.xpath("//div[@class=\"cen-right-align\"]/fieldset/select"));
        Select s1=new Select(dropdown);
        // s1.selectByIndex(1);
        s1.selectByVisibleText("Option2");
         
        WebElement checkbox=driver.findElement(By.cssSelector("#checkBoxOption2"));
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
 	    
 	    //Switch window 	    
 	     String parentwindow=driver.getWindowHandle();
         driver.findElement(By.xpath("//button[@class=\"btn-style class1\"]")).click();
         Set<String> set=driver.getWindowHandles();
         for(String w:set)
         {
        	  if(!w.equals(parentwindow))
        	  {
        		 driver.switchTo().window(w);
        		 System.out.println(driver.getTitle());
        		 driver.close();
        	  }
         }
         driver.switchTo().window(parentwindow);
         
         Thread.sleep(2000);
         
         //Switch tab
         String parenttab=driver.getWindowHandle();
         driver.findElement(By.id("opentab")).click();
              
         Set<String> set1=driver.getWindowHandles();
         
         for(String t:set1)
         {
        	  if(!t.equals(parenttab))
        	  {
        		  driver.switchTo().window(t);
        		  System.out.println(driver.getTitle());
        		  driver.close();
        	  }
         }
 	    driver.switchTo().window(parenttab);
 	    
 	    Thread.sleep(2000);
 	    
 	    //Alert Button
 	    driver.findElement(By.id("name")).sendKeys("Ramya");
 	    driver.findElement(By.xpath("//input[@id=\"alertbtn\"]")).click();
 	    
 	    Alert al=driver.switchTo().alert();
 	    al.accept();
 	    
 	    driver.findElement(By.id("name")).sendKeys("Ramya");
 	    driver.findElement(By.cssSelector("#confirmbtn")).click();
 	    Alert al2=driver.switchTo().alert();
 	    al2.dismiss();
 	     	    
 	    JavascriptExecutor js=(JavascriptExecutor)driver;
 	    js.executeScript("window.scrollBy(0,800)");
 	    
 	    
 	    List<WebElement> li2=driver.findElements(By.xpath("//table[@id=\"product\"]/tbody/child::tr[5]  /child::td[2]"));
 	    for(WebElement wb:li2)
 	    {
 	    	 System.out.println(wb.getText());
 	    }
         
 	    WebElement hover=driver.findElement(By.id("mousehover"));
 	    Actions ac=new Actions(driver);
 	    ac.moveToElement(hover).perform();
 	    
 	    Thread.sleep(2000);
 	    
 	    
 	    WebElement frame1=driver.findElement(By.xpath("//iframe[@id=\"courses-iframe\"]"));
 	    driver.switchTo().frame(frame1); 	    
 	    
 	    WebElement button1=driver.findElement(By.linkText("Courses"));
 	    button1.click();
 	    
 	    driver.switchTo().defaultContent();
 	    
 	    TakesScreenshot screen=(TakesScreenshot) driver;
 	    File src=screen.getScreenshotAs(OutputType.FILE);
 	    File dest=new File("D:\\automation\\New Bitmap image.bmp");
 	    FileUtils.copyFile(src, dest);
 	    
 	   List<WebElement> links=driver.findElements(By.tagName("a"));
 	   System.out.println("Link size="+links.size());
 	   
 	   for(WebElement link:links)
 	   {
 		   
 		   String url=link.getAttribute("href");
 		  if(url==null || url.isEmpty())
		   {
			   continue;
		   }
 		   URL linkurl=new URL(url);
 		   
 		   HttpURLConnection con=(HttpURLConnection)linkurl.openConnection();
  		   con.connect();
 		   
 		   int responsecode=con.getResponseCode();
 		   if(responsecode>=400)
 		   {
 			   System.out.println(url+" is broken link "+responsecode);
 		   }
 		   else
 		   {
 			  System.out.println(url+" is a valid link "+responsecode);
 		   }
 	   }
 	}

}
