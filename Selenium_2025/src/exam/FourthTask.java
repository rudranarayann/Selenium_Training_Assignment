package exam;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class FourthTask {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://www.barbequenation.com/");
		Thread.sleep(3000);
		String secId = driver.getWindowHandle();
		System.out.println(secId);
		Thread.sleep(3000);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(3000);
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		Point pos=driver.manage().window().getPosition();
		System.out.println(pos);
		driver.quit();

	}

}
