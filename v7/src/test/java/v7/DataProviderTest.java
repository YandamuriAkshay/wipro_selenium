package v7;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;

public class DataProviderTest {

    // 1️ Data provider with multiple username/password sets
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"Admin", "admin123"},   // valid credentials
            {"Admin", "wrongpass"}, // invalid password
            {"wrongUser", "admin123"} // invalid username
        };
    }

    // 2️ Test method using DataProvider
    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.manage().window().maximize();

        // Open OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Enter username
        WebElement userField = driver.findElement(By.name("username"));
        userField.sendKeys(username);

        // Enter password
        WebElement passField = driver.findElement(By.name("password"));
        passField.sendKeys(password);

        // Click login
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // 🔹 Simple validation: check if dashboard OR error message appears
        try {
            // If dashboard loads, logo should be visible
            WebElement dashboard = driver.findElement(By.cssSelector("img[alt='client brand banner']"));
            
            Assert.assertTrue(dashboard.isDisplayed(), "Dashboard not visible for user: " + username);
            
            System.out.println("Login successful with: " + username + " | " + password);
            
        } catch (Exception e) {
            // Otherwise, error message should appear
            WebElement errorMsg = driver.findElement(By.cssSelector("p.oxd-alert-content-text"));
            
            Assert.assertTrue(errorMsg.isDisplayed(), "Error message not shown for user: " + username);
            
            System.out.println("Login failed with: " + username + " | " + password);
        }

        driver.quit();
    }
}
