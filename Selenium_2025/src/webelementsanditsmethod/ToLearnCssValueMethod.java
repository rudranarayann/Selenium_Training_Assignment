package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnCssValueMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(300);
		
		driver.get("https://www.actitime.com/");
		Thread.sleep(3000);
		
		WebElement tostroLinktext = driver.findElement(By.linkText("Try actiTIME for Free"));
		System.out.println(tostroLinktext.getCssValue("border-radius"));
		System.out.println(tostroLinktext.getCssValue("font-size"));
		System.out.println(tostroLinktext.getCssValue("height"));
		System.out.println(tostroLinktext.getCssValue("max-width"));
		System.out.println(tostroLinktext.getCssValue("background-color"));
		Thread.sleep(3000);
		
		driver.quit();
		
		

	}

}
