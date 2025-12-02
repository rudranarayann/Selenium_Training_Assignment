package automationProjectEndToEnd;

import java.beans.Transient;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_DWS_008R {

	@Test
	public void toNavigateRegisterPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demowebshop.tricentis.com/");

		driver.findElement(By.linkText("Register")).click();

		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Chiku");
		driver.findElement(By.id("LastName")).sendKeys("Chinmay");
		driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Chiku@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Chiku@123");

		driver.findElement(By.id("register-button")).click();

		driver.quit();

	}

}
