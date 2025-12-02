package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnId {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Lunch Browser
		
		ChromeDriver driver =new ChromeDriver();
		
		//Maximize the browser
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//navigate the webpage
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Enter the username in username text field
		driver.findElement(By.id("email")).sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		//Enter the password in the password textfield
		
//		driver.findElement(By.id("pass")).sendKeys("rudra@123");
		
		WebElement passTextfield = driver.findElement(By.id("pass"));
		passTextfield.sendKeys("rudra@213");
		Thread.sleep(3000);
		
		//Click action perform login button
		
		driver.findElement(By.name("login")).click();

	}

}
