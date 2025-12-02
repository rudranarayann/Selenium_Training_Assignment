package assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountTotalNumberOfLinkPresentUsingFindElementsTagMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	ChromeDriver driver=new ChromeDriver();
	
	driver.get("https://www.flipkart.com/");
	Thread.sleep(3000);
	
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	List<WebElement> links = driver.findElements(By.tagName("a"));
	System.out.println(links);
	System.out.println(links.size());
	
	driver.quit();

	}

}
