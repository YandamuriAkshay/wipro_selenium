package com.example.locators;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByTagNameDemo {

    public static void main(String[] args) {
        
        // Create Chrome WebDriver instance
        WebDriver driver = new ChromeDriver();
        
        // Navigate to the Selenium web form page
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        
        // Wait up to 500 milliseconds for elements to appear
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        
        // Locate first input element by its tag name
        WebElement textBox = driver.findElement(By.tagName("input"));
        
        // Type into the input field
        textBox.sendKeys("jdbc");
        
        // Wait again (optional for demonstration)
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        
        // Get the typed value from the text box
        String response = textBox.getAttribute("value");
        
        // Print the response
        System.out.println("Response is: " + response);
        
        // Wait again (optional)
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        
        // Close the browser
        driver.quit();
    }
}