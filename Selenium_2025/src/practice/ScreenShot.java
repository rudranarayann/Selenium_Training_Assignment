package practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zomato.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		TakesScreenshot reff= (TakesScreenshot) driver;
		
//		File file = reff.getScreenshotAs(OutputType.FILE);
//		
//		
//		
//		File f=new File("./errorShot1/Zomato2.png");
//		
//		FileHandler.copy(file, f);
		
		File temp = driver.findElement(By.xpath("//img[@class='h-8 w-auto lg:h-8 xl:h-10 2xl:h-14'   and @loading='eager']")).getScreenshotAs(OutputType.FILE);
		
		File f1=new File("./errorShot1/Zomato3.png");
		
		FileHandler.copy(temp, f1);
		
		
		Thread.sleep(3000);
	}

}
