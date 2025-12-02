package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnBooleanMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		WebElement log = driver.findElement(By.name("login"));
		System.out.println(log.isDisplayed());
		System.out.println(log.isEnabled());
		System.out.println(log.isSelected());
		Thread.sleep(3000);
		
		driver.quit();

	}

}
