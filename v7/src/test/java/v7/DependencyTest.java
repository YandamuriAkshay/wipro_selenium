package v7;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DependencyTest {
    WebDriver driver;
    WebDriverWait wait;

    // 1️⃣ Start the application
    @Test
    public void startApp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("🚀 Application started");
    }

    // 2️⃣ Login
    @Test(dependsOnMethods = "startApp")
    public void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        System.out.println("✅ Logged in");
    }

    // 3️⃣ Search in dashboard
    @Test(dependsOnMethods = "login")
    public void searchProduct() {
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='Search']")));
        searchBox.sendKeys("Admin");
        System.out.println("🔍 Search done");
    }

    // 4️⃣ Logout
    @Test(dependsOnMethods = "searchProduct")
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.oxd-userdropdown-tab"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']"))).click();
        driver.quit();
        System.out.println("👋 Logged out & browser closed");
    }
}
