package com.example.locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByCSSDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Create Chrome WebDriver instance
        WebDriver driver = new ChromeDriver();
        
        // Navigate to the Selenium web form page
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        
        // Wait up to 500 milliseconds for elements to appear
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        
        // Locate the text input field with id="my-text-id" using a CSS selector and store it in a WebElement.
        WebElement textBox = driver.findElement(By.cssSelector("input#my-text-id"));
        
        // Type into the input field
        textBox.sendKeys("Mysql");
        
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
