package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownAndListBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Lunch the empty chrome Browser(driver is reff type of WebDriver)
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		
		//Navigate the fb page
		driver.get("https://www.facebook.com/r.php?locale=en_GB");
		//givet some time for page is loaded
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//store the locator in this variable
		WebElement selectDay = driver.findElement(By.id("day"));
		WebElement selectMonth = driver.findElement(By.id("month"));
		WebElement selectyear = driver.findElement(By.id("year"));
		
		//create object of Select and pass the locator type variable 
		Select daySelect=new Select(selectDay);
		Select monthSelect=new Select(selectMonth);
		Select yearSelect=new Select(selectyear);
		
		//By using reff call the select Index 
		daySelect.selectByIndex(0);
		monthSelect.selectByIndex(0);
		yearSelect.selectByIndex(0);
		
		//By using reff call the DEselect Index
		daySelect.deselectByIndex(0);
		monthSelect.deselectByIndex(0);
		yearSelect.deselectByIndex(0);
		
		//By using reff call the select value
		daySelect.selectByValue("2");
		monthSelect.selectByValue("2");
		yearSelect.selectByValue("2002");
		//By using reff call the Deselect value
		daySelect.deselectByValue("2");
		monthSelect.deselectByValue("2");
		yearSelect.deselectByValue("2002");
		
		
		//By using reff call the select visibletext
		daySelect.selectByVisibleText("10");
		monthSelect.selectByVisibleText("Mar");
		yearSelect.selectByVisibleText("2017");
		
		//By using reff call the Deselect visibletext
		daySelect.deselectByVisibleText("10");
		monthSelect.deselectByVisibleText("Mar");
		yearSelect.deselectByVisibleText("2017");
		
		
		//call the geting all option present inside the list and store it
		List<WebElement> allDay = daySelect.getOptions();
		List<WebElement> allMonth = monthSelect.getOptions();
		List<WebElement> allYear = yearSelect.getOptions();
		
		//fetching tha all elements
		for(WebElement i:allDay) {
			System.out.println(i.getText());
		}
		
		for(WebElement i:allMonth) {
			System.out.println(i.getText());
		}
		
		
		for(WebElement i:allYear) {
			System.out.println(i.getText());
		}
		
		//getting first select option
		WebElement firstDayselect = daySelect.getFirstSelectedOption();
		WebElement firstMonthselect = monthSelect.getFirstSelectedOption();
		WebElement firstYearselect = yearSelect.getFirstSelectedOption();
		//print the first select option
		System.out.println(firstDayselect);
		System.out.println(firstMonthselect);
		System.out.println(firstYearselect);
		
		
		//Gett all select option
		List<WebElement> allSelectDay = daySelect.getAllSelectedOptions();
		List<WebElement> allSelectMonth = monthSelect.getAllSelectedOptions();	
		List<WebElement> allSelectYear = yearSelect.getAllSelectedOptions();
		
		//fetch the all all select option
		for(WebElement i:allSelectDay) {
			System.out.println(i.getText());
		}
		
		for(WebElement i:allSelectMonth) {
			System.out.println(i.getText());
		}
		
		
		for(WebElement i:allSelectYear) {
			System.out.println(i.getText());
		}
		
		//Check its multiple or not 
		System.out.println(daySelect.isMultiple());
		System.out.println(monthSelect.isMultiple());
		System.out.println(yearSelect.isMultiple());
		
		//navigate another page
		driver.get("https://demoqa.com/select-menu");
		//find the locator
		WebElement selectCar = driver.findElement(By.id("cars"));
		//Create an object
		Select carSelect=new Select(selectCar);
		//select the index,value and visible text
		carSelect.selectByIndex(0);
		carSelect.selectByValue("saab");
		carSelect.selectByVisibleText("Audi");
		//deselect all the list
		carSelect.deselectAll();
		
		
		
		//quit the sever
		driver.quit();
		
		
		
		
		

	}

}
