package dropdownListBoxHandle;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnGetOptionMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/r.php?locale=en_GB");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement selectDay = driver.findElement(By.id("day"));
		WebElement selectMonth = driver.findElement(By.id("month"));
		WebElement selectYear = driver.findElement(By.id("year"));
		
		Select daySelect=new Select(selectDay);
		Select monthSelect=new Select(selectMonth);
		Select yearSelect=new Select(selectYear);
		
		daySelect.selectByIndex(4);
		monthSelect.selectByValue("11");
		yearSelect.selectByVisibleText("2002");
		
		List<WebElement> allDay = daySelect.getOptions();
		List<WebElement> allMonth = monthSelect.getOptions();
		List<WebElement> allYear = yearSelect.getOptions();
		
		for(WebElement i: allDay) {
			System.out.println(i.getText());
		}
		
		driver.quit();

	}

}
