package com.example.locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByXpathDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		// Create Chrome WebDriver instance
        WebDriver driver = new ChromeDriver();
        
        // Navigate to the Selenium web form page
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        
        // Wait up to 1000 milliseconds for elements to appear
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
        
        // Locate the input element using XPath
        WebElement textBox = driver.findElement(By.xpath("//input[@id='my-text-id']"));
        
        
        // Type into the input field
        textBox.sendKeys("Hi Akshay");
        
        // Get the typed value from the text box
        String response = textBox.getAttribute("value");
        
        // Print the response
        System.out.println("Response is: " + response);
        
        // Wait again (optional)
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
        
        Thread.sleep(1000);
        
        // Close the browser
        driver.quit();
	}

}
