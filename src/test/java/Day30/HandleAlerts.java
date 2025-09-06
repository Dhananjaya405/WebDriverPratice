package  Day30;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.manage().window().maximize();
		
		/*driver.findElement(By.xpath("//*[@id=\'content\']/div/ul/li[1]/button")).click();
		Thread.sleep(5000);

		
		
		Alert myalert=driver.switchTo().alert();
		
		myalert.accept();
		
		
		driver.switchTo().alert().accept();*/
		
		/*driver.findElement(By.xpath("//*[@id=\'content\']/div/ul/li[2]/button")).click();
		
		Thread.sleep(5000);
		
		driver.switchTo().alert().accept();
		
	driver.switchTo().alert().dismiss(); */
		
		driver.findElement(By.xpath("//*[@id=\'content\']/div/ul/li[3]/button")).click();
		
		Alert myalert=driver.switchTo().alert();
		
		System.out.println("Text msg on alert:" + myalert.getText());
		
		myalert.sendKeys("John");
		
		myalert.accept();
		
		String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
		
		if (res.contains("john"))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
			
		}		
		
	}
}
