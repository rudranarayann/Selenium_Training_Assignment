package automationProjectEndToEnd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

abstract class TC_DWS_010S extends BasedClass {

	
	@Test
	public void toNivigateSearch() {
		driver.findElement(By.id("small-searchterms")).sendKeys("blue sneekers");
		
		driver.findElement(By.xpath("//input[@name='q']/following-sibling::input")).click();
		
		driver.findElement(By.id("As")).click();
		
		WebElement catagory = driver.findElement(By.id("Cid"));
		WebElement manufacture = driver.findElement(By.id("Mid"));
		
		Select ref=new Select(catagory);
		
		ref.selectByVisibleText("Apparel & Shoes");
		ref.selectByVisibleText("Tricentis");
		
		driver.findElement(By.id("Pf")).sendKeys("3000");
		driver.findElement(By.id("Pt")).sendKeys("4000");
		
		driver.findElement(By.id("Sid")).click();
		
		driver.findElement(By.id("//div[@class='buttons']//input[@value='Search']")).click();
		
		driver.quit();
		
		
		
		
	}
}
