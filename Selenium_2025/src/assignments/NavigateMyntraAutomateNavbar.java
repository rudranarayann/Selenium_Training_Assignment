package assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMyntraAutomateNavbar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		
		List<WebElement> navList = driver.findElements(By.xpath("//div[@class='desktop-navLinks']//a[@class='desktop-main']"));
		
		for(WebElement el: navList) {
			System.out.println(el.getText());
		}

	}

}
