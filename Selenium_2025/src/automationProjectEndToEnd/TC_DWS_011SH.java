package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_011SH {

    @Test
    public void toNavigateShopCart() {
        // Expected values
        final String expectedLoginTitle = "Demo Web Shop. Login";
        final String expectedCartHeading = "Shopping cart";

        // Launch browser
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://demowebshop.tricentis.com/");
            Reporter.log("Browser launched successfully", true);

            // Navigate to Login
            driver.findElement(By.linkText("Log in")).click();
            String actualLoginTitle = driver.getTitle();
            Assert.assertEquals(actualLoginTitle, expectedLoginTitle, "Login page title mismatch");
            Reporter.log("Login page loaded successfully", true);

            // Perform login
            driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
            driver.findElement(By.id("Password")).sendKeys("Chiku@123");
            driver.findElement(By.xpath("//input[@value='Log in']")).click();
            Reporter.log("Logged in successfully", true);

            // Click on Shopping Cart
            WebElement cartLink = driver.findElement(By.xpath("//span[text()='Shopping cart']"));
            cartLink.click();

            // Wait for Shopping Cart page heading
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Shopping cart')]")));

            // Validate heading
            String actualHeading = heading.getText().trim();
            Assert.assertEquals(actualHeading, expectedCartHeading, "Page heading mismatch!");
            Reporter.log("Shopping cart page validated successfully", true);

        } finally {
            driver.quit();
            Reporter.log("Browser closed", true);
        }
    }
}
