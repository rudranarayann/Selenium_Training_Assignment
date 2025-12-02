package webelementsanditsmethod;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetattributeMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.get("https://www.actitime.com/");
		Thread.sleep(3000);
		
		@Nullable
		String getattribute = driver.findElement(By.linkText("Try actiTIME for Free")).getAttribute("class");
		System.out.println(getattribute);
		Thread.sleep(3000);
		
		String getattributeWithhref = driver.findElement(By.linkText("Try actiTIME for Free")).getAttribute("href");
		System.out.println(getattributeWithhref);
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
