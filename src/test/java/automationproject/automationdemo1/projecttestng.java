package automationproject.automationdemo1;

import java.io.IOException;


import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class projecttestng {
    WebDriver driver;
 
    @BeforeTest
	public void beforetest()
	{
		System.out.println("Test Started");
		
	}
	
	@AfterTest
	public void aftertest()
	{
		System.out.println("Test Completed");
		
	}
	
	//Browser Launching
	@Test(priority=1, groups= {"smoke","regression"})
	public void launchbrowser()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	//Browser Navigation
	@Test(priority=1, groups= {"smoke","regression"})
	public void navigatebrowser()
	{
		//driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");		
	}
	
	//User Details
	@Test(priority=2, groups="smoke")
	public void userinfo()
	{
		driver.findElement(By.id("name")).sendKeys("Ramya");
		driver.findElement(By.id("email")).sendKeys("ramya@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9611217612");
		driver.findElement(By.id("textarea")).sendKeys("Saravanampatti");
	}
	
	//Radio Button
	@Test(priority=3)
	public void radio()
	{
	 driver.findElement(By.id("female")).click();;
	}
	
	
	//Check Box
	@Test(priority=4)
	public void checkbox1()
	{
		List<WebElement> list=driver.findElements(By.xpath
				("//div[@class=\"form-group\"]/following-sibling::div[3]/child::div"));
		for(WebElement check:list )
		{
			 if(check.isDisplayed())
			 {
				if(check.isEnabled())
				{
					if(!check.isSelected())
					{
						check.click();
					}
					else
					{
						System.out.println("Already Selected");
					}
				 }
			  }	
		     }
		}
	
	//Static Dropdown menu
	@Test(priority=5)
	public void dropdown()
	{
		WebElement drop=driver.findElement(By.id("country"));
		Select s1=new Select(drop);
		s1.selectByValue("india");
	}
	
	//Colors dropdown
	@Test(priority=6)
	public void colors()
	{
		WebElement colors=driver.findElement(By.id("colors"));
		Select s1=new Select(colors);
		s1.selectByIndex(5);
	
	}
	
	//List Sorting
	@Test(priority=7)
	public void sortedlists()
	{
		List<WebElement> lists=driver.findElements(By.id("animals"));
		List<String> sortlist=new ArrayList<>();
		for(WebElement wb:lists)
		{
			sortlist.add(wb.getText());
		}
		
		List<String> templist=new ArrayList<>(sortlist);
		Collections.sort(templist);
		
		if(templist.equals(sortlist))
		{
			System.out.println("The list are sorted");
		}
		else
		{
			System.out.println("The lists are not sorted");
		}
	}
	
	//Date Selection
	@Test(priority=8, groups="smoke")
	public void datepicker1()
	{
		WebElement date1=driver.findElement(By.id("datepicker"));
		date1.sendKeys("07/28/1990",Keys.ESCAPE);
	}
	
	//Date Selection
	@Test(priority=9, groups="smoke")
	public void datepicker2()
	{
		 
		WebElement date2=driver.findElement(By.id("txtDate"));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(4));
		wait.until(ExpectedConditions.elementToBeClickable(date2)).click();
		
		WebElement month=driver.findElement(By.className("ui-datepicker-month"));
		Select s1=new Select(month);
		s1.selectByVisibleText("Jan");
		
		WebElement year=driver.findElement(By.className("ui-datepicker-year"));
		Select s2=new Select(year);
		s2.selectByValue("2025");
		
		WebElement day=driver.findElement(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td[4]/a"));
		wait.until(ExpectedConditions.elementToBeClickable(day)).click();

	}
		
	//Date Selection
	@Test(priority=10)
	public void datepicker3()
	{
		WebElement startdate=driver.findElement(By.id("start-date"));
		startdate.sendKeys("01-02-2026");
		
		WebElement enddate=driver.findElement(By.id("end-date"));
		enddate.sendKeys("01-03-2026");
		
		WebElement submit=driver.findElement(By.className("submit-btn"));
		submit.click();

	}
	
	//File Upload
	@Test(priority=11,groups="regression")
	public void uploadfile()
	{
		WebElement file=driver.findElement(By.id("singleFileInput"));
		file.sendKeys("D:\\automation project.txt");
		
		WebElement upload=driver.findElement(By.xpath("//form[@id=\"singleFileForm\"]/input/following-sibling::button"));
		upload.click();
	}
	
	//Multiple file upload
	@Test(priority=12)
	public void uploadmultifile()
	{
		String file1="D:\\automation project.txt";
		String file2="D:\\automation\\auto.png";
		String files=file1+"\n"+file2;
		WebElement file=driver.findElement(By.id("multipleFilesInput"));
		file.sendKeys(files);
		
		WebElement upload=driver.findElement(By.cssSelector("form[id=\"multipleFilesForm\"] button"));
		upload.click();
	}
	
	//WebTable
	@Test(priority=12,groups="regression")
	public void statictable()
	{
		List<WebElement> li=driver.findElements(By.xpath("//div[@class=\"columns-inner\"]/div/div/div/div[3]/div/table/tbody/tr[5]/td"));
		
		for(WebElement course:li)
		{
			System.out.println(course.getText());
		}
	}
	
	//Dynamic WebTable
	@Test(priority=13,groups="regression")
	public void dynamictable()
	{
     List<WebElement> li=driver.findElements(By.xpath("//table[@id=\"taskTable\"]/tbody/tr[3]"));
		
		for(WebElement browser:li)
		{
			System.out.println("name|CPU|disk|memory|Network");
			System.out.println(browser.getText());
		}
	}
	
	//Form Filling
	@Test(priority=14, dependsOnGroups="smoke")
	public void form()
	{
		WebElement sect1=driver.findElement(By.id("input1"));
		sect1.sendKeys("This is a Automation page. We can test the page using  selenium Automation code.");
		
		driver.findElement(By.id("btn1")).click();
	}
	
	//Web Search
	@Test(priority=15)
	public void wikisearch() throws InterruptedException
	{
		String parentwindow=driver.getWindowHandle();
		WebElement text=driver.findElement(By.cssSelector(".wikipedia-search-input"));
		text.sendKeys("testing");
		WebElement search=driver.findElement(By.className("wikipedia-search-button"));
		search.click();
		
		Thread.sleep(2000);
		
		List<WebElement> li=driver.findElements(By.linkText("Testing effect"));
		
		for(WebElement wb:li)
		{
			if(wb.getText().equalsIgnoreCase("Testing effect"))
			{
				wb.click();
			}
		}
		
		Set<String> set=driver.getWindowHandles();
		for(String w:set) {
			if(!w.equals(parentwindow))
			{
				driver.switchTo().window(w);
				Thread.sleep(4000);
				driver.close();
			}
			driver.switchTo().window(parentwindow);
		}
		
	}
	
	//Alert
	@Test(priority=16, groups="regression")
	public void alert() throws InterruptedException
	{
		WebElement simple=driver.findElement(By.id("alertBtn"));
		simple.click();
		Alert al=driver.switchTo().alert();
		Thread.sleep(2000);
		al.accept();
		
		WebElement confirm=driver.findElement(By.id("confirmBtn"));
		confirm.click();
		Alert a2=driver.switchTo().alert();
		Thread.sleep(2000);
		a2.dismiss();

		WebElement prompt=driver.findElement(By.id("promptBtn"));
		prompt.click();
		Alert a3=driver.switchTo().alert();
		Thread.sleep(2000);
		a3.sendKeys("Harry");
		a3.accept();

	}
	
	//Alert
	@Test(priority=17,groups={"smoke","regression"}, invocationCount=2)
	public void switchtab() throws InterruptedException
	{
		String parenttab=driver.getWindowHandle();
		WebElement tab=driver.findElement(By.xpath("//button[text()=\"New Tab\"]"));
		tab.click();
		Set<String> set=driver.getWindowHandles();
		for(String w:set)
		{
			if(!w.equals(parenttab))
			{
				driver.switchTo().window(w);
				Thread.sleep(2000);
				driver.close();
			}
			driver.switchTo().window(parenttab);
		}
	}
	
	//Alert
	@Test(priority=18,groups={"smoke","regression"})
	public void popupwindow() throws InterruptedException
	{
		String parentwindow=driver.getWindowHandle();
		WebElement window=driver.findElement(By.id("PopUp"));
		window.click();
		Set<String> set=driver.getWindowHandles();
		for(String w:set)
		{
			if(!w.equals(parentwindow))
			{
				driver.switchTo().window(w);
				Thread.sleep(2000);
				driver.close();
			}
			driver.switchTo().window(parentwindow);
		}
	}
	
	//Actions class
	@Test(priority=19, groups="smoke")
	public void mousehover() throws InterruptedException
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		
		WebElement hover=driver.findElement(By.className("dropbtn"));
		Actions act=new Actions(driver);
		act.moveToElement(hover).build().perform();
		Thread.sleep(2000);
		
		WebElement click=driver.findElement(By.xpath("//button[text()=\"Copy Text\"]"));
		act.doubleClick(click).build().perform();
		Thread.sleep(2000);
		
		WebElement source=driver.findElement(By.xpath("//div[@id=\"draggable\"]/p"));
		WebElement destination=driver.findElement(By.id("droppable"));
		act.dragAndDrop(source, destination).build().perform();
		Thread.sleep(2000);
		
		WebElement slider=driver.findElement(By.xpath("//div[@class=\"ui-slider-range ui-corner-all ui-widget-header\"]/following-sibling::span[2]"));
		act.dragAndDropBy(slider, 50, 0).build().perform();
		Thread.sleep(2000);
	}
	
	//Scrolling
	@Test(priority=20)
	public void scrollingdropdown()
	{
		driver.findElement(By.id("comboBox")).click();
		WebElement dropdown=driver.findElement(By.xpath("//div[@id=\"dropdown\"]/div[12]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",dropdown);
		dropdown.click();
	}
	
	//Broken Links
	@Test(priority=21)
	public void brokenlinks() throws IOException 
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total Links= "+li.size());
      	for(WebElement link:li)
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
	         System.out.println(url+" is Broken Links "+responsecode);
            }
			else
			{
				System.out.println(url+" is Valid Links "+responsecode);
			}
			
		}
	}
	
	//Shadow Dom
	@Test(priority=22)
	public void shadowdom()
	{
		WebElement shadowhost=driver.findElement(By.cssSelector("#shadow_host"));
		SearchContext shadow=shadowhost.getShadowRoot();
		WebElement blog=shadow.findElement(By.cssSelector("input[type=\"text\"]"));
		blog.sendKeys("sports");
		
		
		
	}
	
	//Test Fail
	@Test(priority=22, dependsOnMethods="launchbrowser")
	public void testmethod()
	{
		Assert.fail();
	}
	
	//Test Skip 
	@Test(priority=22,dependsOnMethods="testmethod")
	public void testmethod1()
	{
		System.out.println("Hello World");
	}
	
}
		
	
	
	

