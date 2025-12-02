package assignments;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FacebookUsingUpcasting {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		Thread.sleep(3000);

		driver.get("https://www.facebook.com/");

		Thread.sleep(3000);

		boolean btn = driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();

		if(btn==true) {
			System.out.println("Logo is displayed: ");
		}else {
			System.out.println("Logo is not displayed:");
		}
		
		Thread.sleep(3000);
		driver.quit();

	}

}
