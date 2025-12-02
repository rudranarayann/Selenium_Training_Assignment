package exam;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskThree {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.navigate().to("https://www.olivegarden.com/");
		Thread.sleep(3000);
		Dimension getsize = driver.manage().window().getSize();
		System.out.println(getsize);
		System.out.println(getsize.getHeight());
		System.out.println(getsize.getWidth());
		Thread.sleep(3000);
		Dimension dm=new Dimension(500,500);
		driver.manage().window().setSize(dm);
		Thread.sleep(3000);
		driver.quit();

	}

}
