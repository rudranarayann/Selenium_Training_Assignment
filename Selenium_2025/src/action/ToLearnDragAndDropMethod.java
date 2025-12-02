package action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class ToLearnDragAndDropMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@src='../../demoSite/practice/droppable/photo-manager.html']"));
		driver.switchTo().frame(iframe);
		
		WebElement image1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement image2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement image3 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
		WebElement image4 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
		
		WebElement trash = driver.findElement(By.id("trash"));
		
		Actions action=new Actions(driver);
		
		action.dragAndDrop(image1, trash).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image2, trash).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image3, trash).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image4, trash).perform();
		Thread.sleep(5000);
		
		
		WebElement galery = driver.findElement(By.id("gallery"));
		
		action.dragAndDrop(image1, galery).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image2, galery).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image3, galery).perform();
		Thread.sleep(3000);
		action.dragAndDrop(image4, galery).perform();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
