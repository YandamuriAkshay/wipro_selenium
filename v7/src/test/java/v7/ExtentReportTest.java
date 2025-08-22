package v7;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    // Setup Extent Report
    @BeforeTest
    public void startReport() {
        extent = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReport.html");
        extent.attachReporter(spark);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Example Test
    @Test
    public void demoReport() throws IOException {
        test = extent.createTest("Google Test").assignAuthor("You")
                     .assignCategory("Functional Test")
                     .assignDevice("Chrome");

        driver.get("https://google.com");
        test.log(Status.PASS, "Opened Google");

        // take screenshot
        String screenshotPath = captureScreenshot("google_home");
        test.addScreenCaptureFromPath(screenshotPath);

        // search box check
        boolean isDisplayed = driver.findElement(By.name("q")).isDisplayed();
        if (isDisplayed) {
            test.pass("Search box is visible");
        } else {
            test.fail("Search box not found");
        }
    }

    // Utility to capture screenshot
    public String captureScreenshot(String fileName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = System.getProperty("user.dir") + "/screenshots/" + fileName + ".png";
        FileHandler.createDir(new File(System.getProperty("user.dir") + "/screenshots/"));
        FileHandler.copy(src, new File(path));
        return path;
    }

    // Close Report + Browser
    @AfterTest
    public void endReport() {
        driver.quit();
        extent.flush();
    }
}
