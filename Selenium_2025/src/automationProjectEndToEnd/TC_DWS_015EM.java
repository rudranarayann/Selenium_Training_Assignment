package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_015EM {
	
	String share="Computing and Internet";
	@Test
	public void books() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/ ");
		Reporter.log("Browser got lunched: ");
		driver.manage().window().maximize();
		Reporter.log("Browser got Maximize: ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Reporter.log("click on Books", true);
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath(
				"//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000130_computing-and-internet_125.jpeg']"))
				.click();
		Reporter.log("Click on email to a your frined button", true);
		driver.findElement(By.xpath("//input[@value='Email a friend']")).click();
		Reporter.log("Add yor friend email and  click on send button", true);
		driver.findElement(By.id("FriendEmail")).sendKeys("duragparasundrapra@gamil.ciom");
		driver.findElement(By.name("send-email")).click();
		String prod = driver.findElement(By.linkText("Computing and Internet")).getText();
		Assert.assertEquals(share, prod);
		Reporter.log("Email sent sucessfull messsage should be displayed", true);
		
		driver.quit();
	}

}
