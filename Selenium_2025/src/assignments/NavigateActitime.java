package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateActitime {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.actitime.com/free-online-trial");
		Thread.sleep(3000);
		
		WebElement firstNameTextField = driver.findElement(By.id("FirstName"));
		firstNameTextField.sendKeys("Rudranarayan");
		Thread.sleep(3000);
		
		WebElement lastNameTextField = driver.findElement(By.id("LastName"));
		lastNameTextField.sendKeys("Nayak");
		Thread.sleep(3000);
		
		WebElement emailTextField = driver.findElement(By.id("Email"));
		emailTextField.sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.id("Company")).sendKeys("Epsum Labs Pvt.ltd");
		Thread.sleep(3000);
		
		WebElement confirmBtn = driver.findElement(By.id("confirm-button"));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmBtn);

		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
