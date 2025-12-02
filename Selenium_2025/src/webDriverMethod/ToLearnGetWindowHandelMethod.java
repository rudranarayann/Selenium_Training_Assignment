package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetWindowHandelMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
