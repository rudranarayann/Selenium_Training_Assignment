package dropdownListBoxHandle;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnDeselectMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoqa.com/select-menu");
		
		
		
		
		WebElement selectList = driver.findElement(By.id("cars"));
		
		Select listSelect=new Select(selectList);
		
		listSelect.selectByValue("volvo");
		listSelect.selectByIndex(2);
		listSelect.selectByVisibleText("Audi");
		
		
		listSelect.deselectByIndex(2);
		
		
		listSelect.selectByIndex(2);
		
		
		
		listSelect.deselectAll();

		
		
		driver.quit();
		
		

	}

}
