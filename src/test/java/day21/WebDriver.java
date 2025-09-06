package day21;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver {
	public static void main(String[]args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://Facebook.com/");
	driver.findElement(By.xpath("//*[@id=\'email\']")).sendKeys("8297535169");
	
	
	driver.findElement(By.linkText("Forgotten password?")).click();
		
	}

}
