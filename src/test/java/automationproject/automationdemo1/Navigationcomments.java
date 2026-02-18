package automationproject.automationdemo1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Navigationcomments {
public static void main(String[] args) {
	WebDriver driver=new EdgeDriver();
	driver.navigate().to("https://www.youtube.com/");
	driver.navigate().back();
	driver.navigate().forward();
	driver.navigate().refresh();
	
}
}
