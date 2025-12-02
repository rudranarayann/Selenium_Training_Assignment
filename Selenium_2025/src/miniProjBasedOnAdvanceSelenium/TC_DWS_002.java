package miniProjBasedOnAdvanceSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_DWS_002 extends BasedClass {

	String expectedResult = "Computers";

	@Test
	public void navigateComputers() {
		driver.findElement(By.partialLinkText("Computers")).click();
		String actualResult = driver.findElement(By.partialLinkText("Computers")).getText();
		
		SoftAssert reff=new SoftAssert();
		reff.assertEquals(actualResult, expectedResult);
		reff.assertAll();
		Reporter.log("Computers page successfully loaded", true);

	}

}
