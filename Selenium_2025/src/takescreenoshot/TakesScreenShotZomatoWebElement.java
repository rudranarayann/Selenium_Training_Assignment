package takescreenoshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenShotZomatoWebElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.zomato.com/");
		Thread.sleep(3000);

		File temp = driver
				.findElement(By.xpath("//div[@class='mb-6 2xl:mb-" + "8']/img[@loading='eager' and @src='https://b.z"
						+ "mtcdn.com/web_assets/8313a97515fcb0447d2d77c2" + "76532a511583262271.png' ]"))
				.getScreenshotAs(OutputType.FILE);

		File src = new File("./errorShot1/Zomato.png");
		
		FileHandler.copy(temp, src);

	}

}
