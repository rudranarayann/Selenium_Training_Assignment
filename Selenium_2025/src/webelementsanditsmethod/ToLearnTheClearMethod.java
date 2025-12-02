package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnTheClearMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.get("https://demo.vtiger.com/vtigercrm/");
		
		Thread.sleep(3000);
		
		WebElement userNameTextField = driver.findElement(By.id("username"));
		
		userNameTextField.clear();
		Thread.sleep(3000);
		userNameTextField.sendKeys("newadmin@gmail.com");
		Thread.sleep(3000);
		
		driver.quit();

	}

}
