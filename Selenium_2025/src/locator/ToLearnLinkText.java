package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnLinkText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.id("Email")).sendKeys("admin@1234.com");
		Thread.sleep(3000);
		
		driver.findElement(By.id("Password")).sendKeys("admin@123");
		Thread.sleep(3000);
		
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
