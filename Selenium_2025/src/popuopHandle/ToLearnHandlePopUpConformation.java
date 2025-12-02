package popuopHandle;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHandlePopUpConformation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://licindia.in/buy-online?utm_source=Google_Search_"
				+ "Brand&utm_medium=Banner&utm_campaign=PD_Google_LIC_Sep_Dec_"
				+ "2025&gad_source=1&gad_campaignid=23050989792&gbraid=0AAAAAqqtO5"
				+ "qYmQabKeCBg3QJ-NRKe-h1J&gclid=CjwKCAjwjffHBhBuEiwAKMb8pIN2qnz5R"
				+ "-ml9E6j7OGkgCGe2PJvJCxdQqphUoSbhwngvvxMzH_BgxoCgBIQAvD_BwE");
		
		driver.findElement(By.partialLinkText("Login")).click();
		Thread.sleep(3000);
		
		
		//handle alert
		Alert handleConfirmation = driver.switchTo().alert();
		
		System.out.println(handleConfirmation.getText());
		
		//handleConfirmation.accept();//click on the ok button
		handleConfirmation.dismiss();//click on cancel button
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
