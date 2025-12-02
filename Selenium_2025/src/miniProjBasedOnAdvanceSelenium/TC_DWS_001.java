package miniProjBasedOnAdvanceSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_001 extends BasedClass {

	String expectedResult = "Books";

	@Test
	public void navigateBooks() {
		driver.findElement(By.partialLinkText("Books")).click();
		String actualResult = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
		
		Assert.assertEquals(actualResult, expectedResult,"Sucessfully Books page load");
		Reporter.log("Books page successfully loaded", true);

		
//		if(expectedResult.equals(actualResult)) {
//		Reporter.log("Navigate Books Page Sucessfully", true);
//		}else {
//			Reporter.log("Failed navigate Books page",true);
//		}

	}

}
