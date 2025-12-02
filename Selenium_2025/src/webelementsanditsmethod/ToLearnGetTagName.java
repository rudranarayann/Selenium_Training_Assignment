package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetTagName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.get("https://www.actitime.com/");
		Thread.sleep(3000);
		WebElement tagName = driver.findElement(By.linkText("Try actiTIME for Free"));
		System.out.println(tagName.getTagName());
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
		

	}

}
