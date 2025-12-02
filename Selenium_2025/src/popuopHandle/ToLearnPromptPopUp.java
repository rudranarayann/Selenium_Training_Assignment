package popuopHandle;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnPromptPopUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt");
		
		driver.switchTo().frame("iframeResult");
		
		driver.findElement(By.xpath("//button[@onClick='myFunction()']")).click();
		
		Alert handlePrompt = driver.switchTo().alert();
		
		System.out.println(handlePrompt.getText());
		
		handlePrompt.sendKeys("Rudra");
		Thread.sleep(3000);
		handlePrompt.accept();
		Thread.sleep(3000);
		
		driver.quit();
		
		

	}

}
