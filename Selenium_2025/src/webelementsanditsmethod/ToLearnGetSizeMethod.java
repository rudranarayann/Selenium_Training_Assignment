package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSizeMethod {
	public static void main(String[] arg) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		Dimension sizeOfElement = driver.findElement(By.name("login")).getSize();
		System.out.println(sizeOfElement);
		System.out.println(sizeOfElement.getWidth());
		System.out.println(sizeOfElement.getHeight());
		Thread.sleep(3000);
		
		driver.quit();
	}

}
