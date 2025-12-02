package action;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnMoveByOffsetMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.qvc.com/");
		Thread.sleep(3000);
		
		Actions action=new Actions(driver);
		action.moveByOffset(266, 39).perform();
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
