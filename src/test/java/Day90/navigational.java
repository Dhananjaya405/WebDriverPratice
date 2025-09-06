package Day90;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigational {
	public static void main(String[]args)
	{
		WebDriver driver =new ChromeDriver ();
		
	driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
	driver.manage().window().maximize();

		
	
		
	}
	
}