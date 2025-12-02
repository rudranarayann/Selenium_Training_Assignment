package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnDemoWebShopWiThoutPassSendkeyshandleRegistration {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com/register");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		WebElement gender = driver.findElement(By.id("gender-female"));
		WebElement firstName = driver.findElement(By.id("FirstName"));
		WebElement lastName = driver.findElement(By.id("LastName"));
		WebElement email = driver.findElement(By.id("Email"));
		WebElement pwd = driver.findElement(By.id("Password"));
		WebElement confirmPwd = driver.findElement(By.id("ConfirmPassword"));
		WebElement register = driver.findElement(By.id("register-button"));
		
		
		js.executeScript("arguments[0].click()", gender);
		Thread.sleep(3000);
		js.executeScript("arguments[0].value='Subha'", firstName);
		Thread.sleep(3000);
		js.executeScript("arguments[0].value='darsini'", lastName);
		Thread.sleep(3000);
		js.executeScript("arguments[0].value='subha@gmail.com'", email);
		Thread.sleep(3000);
		js.executeScript("arguments[0].value='Subha@1234'", pwd);
		Thread.sleep(3000);
		js.executeScript("arguments[0].value='Subha@1234'", confirmPwd);
		Thread.sleep(3000);
		js.executeScript("arguments[0].click()", register);
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
