package automationProjectEndToEnd;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_DWS_013P extends BasedClass{

	String expectedResult="My account - Customer info";
	@Test
	public void toNavigateProfile() {
		
		driver.findElement(By.xpath("//div[@class='header-links']//a[@class='account']")).click();
		
		String actualResult = driver.findElement(By.xpath("//h1[text()='My account - Customer info']")).getText();
		
		Assert.assertEquals(actualResult, expectedResult,"Profile page navigate sucess fully :");
		
		driver.findElement(By.id("gender-male")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys("Chinmay");
		
		driver.findElement(By.id("LastName")).sendKeys("Chiku");
		
		driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
		
		driver.findElement(By.name("save-info-button")).click();
		
		
		
	}
}
