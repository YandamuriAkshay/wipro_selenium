package v7;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultiThreadTest {

    // This test will run multiple times in parallel
    @Test(threadPoolSize = 3, invocationCount = 6, timeOut = 10000)
    public void openGoogle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        System.out.println("✅ Test executed by Thread ID: " + Thread.currentThread().getId());

        driver.quit();
    }
}
