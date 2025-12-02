package popuopHandle;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHandleAlertPopUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://netbanking.hdfcbank.com/netbanking/");

		// handle frame

		driver.switchTo().frame("login_page");

		driver.findElement(By.linkText("CONTINUE")).click();
		Thread.sleep(3000);
		// to handle alert pop up
		Alert handleAlert = driver.switchTo().alert();

		System.out.println(handleAlert.getText());

		// handleAlert.accept();//click on ok button
		handleAlert.accept();// click on ok button
		Thread.sleep(3000);

		driver.quit();
	}

}
