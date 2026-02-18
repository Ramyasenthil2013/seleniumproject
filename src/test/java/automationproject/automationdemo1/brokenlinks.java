package automationproject.automationdemo1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class brokenlinks {

		

			public static void main(String[] args) throws IOException {
				
				WebDriver driver=new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://artoftesting.com/samplesiteforselenium");
			
				
				List<WebElement> links=driver.findElements(By.tagName("a"));
				
				System.out.println("Total Link : "+links.size());
				
				for(WebElement link:links)
				{
					String url=link.getAttribute("href");
					
					if(url==null ||url.isEmpty())
					{
						continue;
					}
					
					URL linkurl=new URL(url);
					HttpURLConnection con=(HttpURLConnection)linkurl.openConnection();
					con.connect();
					
					int responsecode=con.getResponseCode();
					
					if(responsecode>=400)
					{
						System.out.println(url +" is broken link "+responsecode);
					}
					else
					{
						System.out.println(url +" is valid link "+responsecode);
					}
					
			}
			}
}

				






