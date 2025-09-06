package Day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com");
		driver.manage().window().maximize();
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
	
		
		System.out.println("Display status of logo:" + logo.isDisplayed());
		
		boolean status=driver.findElement(By.xpath("//*[@id='small-searchterms']")).isEnabled();
		System.out.println("Display status:"+status);
		
		driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[1]/div[2]/div[1]/ul/li[1]/a")).click();
		
		WebElement male_rd=driver.findElement(By.xpath("//*[@id=\'gender-male\']"));
		WebElement female_rd=driver.findElement(By.xpath("//*[@id='gender-female']"));
		
		System.out.println("Before selection");
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		System.out.println("After Selection male");
		male_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		System.out.println("After selecting female");
		female_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		boolean newslettersstatus=driver.findElement(By.xpath("//*[@id=\'Newsletter\']")).isSelected();
		System.out.println("Newsletter checkbox status:"+newslettersstatus);
		
	
		
		
		
	
		
		
	
		
		
		

	

	}

}
