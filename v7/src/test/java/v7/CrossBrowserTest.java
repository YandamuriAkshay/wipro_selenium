package v7;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {
	
	//Same test should run on different browsers (Chrome, Firefox, Edge, etc.)
	
	WebDriver driver;

    // This will run before tests
    @Parameters("browser")
    @BeforeTest
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void openGoogle() {
        driver.get("https://www.google.com");
        System.out.println("Opened Google in: " + driver.getClass().getSimpleName());
    }

    @Test(priority = 2)
    public void getTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google", "Title mismatch!");
        System.out.println("Page title is: " + title);
    }

    // Quit browser after all tests finish
    @AfterTest
    public void closeBrowser() {
        driver.quit();
        System.out.println("Browser closed");
    }

}
