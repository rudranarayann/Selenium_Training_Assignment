package webDriverMethod;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSetSizeMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		Dimension sizeOf = driver.manage().window().getSize();
		
		System.out.println(sizeOf);
		
		//Dimension dm=new Dimension(600,300);
		
		driver.manage().window().setSize(new Dimension(600,500));
		Thread.sleep(3000);

		driver.quit();

	}

}
