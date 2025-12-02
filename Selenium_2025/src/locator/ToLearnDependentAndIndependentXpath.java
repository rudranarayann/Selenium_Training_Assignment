package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnDependentAndIndependentXpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://shoppersstack.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[@alt='men']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='manyavar']/../..//button[@type='button']")).click();
		Thread.sleep(9000);
		
		driver.quit();

	}

}
