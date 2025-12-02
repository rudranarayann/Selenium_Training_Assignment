package dropdownListBoxHandle;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSelectClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.facebook.com/reg/?privacy_mut"
				+ "ation_token=eyJ0eXBlIjowLCJjcmVhdGlvbl90aW1l"
				+ "IjoxNzYwNjc3MTU0LCJjYWxsc2l0ZV9pZCI6MzYzOTY5MDQ0O"
				+ "Dc4OTI4fQ%3D%3D");
		
		WebElement selectDay = driver.findElement(By.id("day"));
		WebElement selectMonth = driver.findElement(By.id("month"));
		WebElement selectYear = driver.findElement(By.id("year"));
		
		
		Select daySelect=new Select(selectDay);
		Select monthSelect=new Select(selectMonth);
		Select yearSelect=new Select(selectYear);
		
		daySelect.selectByIndex(3);//day
		monthSelect.selectByValue("11");//month
		yearSelect.selectByVisibleText("2002");//year
		
		
		System.out.println(daySelect.isMultiple());
		System.out.println(monthSelect.isMultiple());
		System.out.println(yearSelect.isMultiple());
		
		driver.quit();
		
		

	}

}
