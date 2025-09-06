package day42;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) {
		



		
		
		WebDriver driver=new ChromeDriver();
		
	
		
		driver.get("https://demo.nopcommerce.com");
		
		driver.manage().window().maximize();
		
		WebElement reglink= driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a"));
		
		Actions act = new Actions(driver);
		
		
		Object keys;
		act.keyDown(Keys.CONTROL).click(reglink).keyUp(Keys.CONTROL).perform();
		
		//Switching to register page 
		
		List<String>ids=new ArrayList(driver.getWindowHandles());
		
		
		//Registration
		
		driver.switchTo().window(ids.get(1));
		
		driver.findElement(By.xpath("//*[@id=\'small-searchterms\']")).sendKeys("Ramu");
		
		
		
		driver.switchTo().window(ids.get(0));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
