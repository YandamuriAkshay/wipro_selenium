package com.example.navigation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigationDemo {

    public static void main(String[] args) {
        
        // Create Chrome WebDriver instance
        WebDriver driver = new ChromeDriver();

        // Set an implicit wait (0.5 seconds here, but generally 3–5 seconds is better)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        // Open Selenium sample web form
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        System.out.println("Title: " + driver.getTitle());

        // Locate link element using XPath and click it
        WebElement webEle = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/div/a"));
        webEle.click();
        System.out.println("Clicked Link");

        // Navigate back to the previous page
        driver.navigate().back();

        // Navigate forward again
        driver.navigate().forward();
        System.out.println("After Navigation: " + driver.getTitle());

        // Navigate back again
        driver.navigate().back();

        // Refresh the current page
        driver.navigate().refresh();

        // Close the browser
        driver.quit();
    }
}
