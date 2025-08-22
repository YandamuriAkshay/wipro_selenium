package t14;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ListenerDemoTest implements UsesDriver {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://google.com");
    }

    @Test
    public void testPass() {
        Assert.assertEquals(driver.getTitle(), "Google"); // should pass
    }

    @Test
    public void testFail() {
        Assert.assertEquals(driver.getTitle(), "NotGoogle"); // will fail
    }

    @Test
    public void testSkip() {
        throw new SkipException("Skipping this test for demo");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Override
    public WebDriver getDriver() {
        return driver;
    }
}
