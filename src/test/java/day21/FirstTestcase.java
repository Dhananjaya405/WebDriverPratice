package day21;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestcase {
	public static void main(String[]args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.quit();
	

	
}

}
		



