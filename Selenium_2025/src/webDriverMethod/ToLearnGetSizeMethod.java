package webDriverMethod;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSizeMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		Dimension sizeOfMaxWindow = driver.manage().window().getSize();
		
		System.out.println(sizeOfMaxWindow);
		
		System.out.println(sizeOfMaxWindow.getHeight());
		System.out.println(sizeOfMaxWindow.getWidth());
		
		driver.manage().window().fullscreen();
		
		Thread.sleep(3000);
		
		driver.manage().window().minimize();
		
		driver.quit();

	}

}
