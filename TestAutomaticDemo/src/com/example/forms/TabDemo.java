package com.example.forms;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 // Create a new instance of Chrome browser
        WebDriver driver = new ChromeDriver();
        
        // Maximise the browser window
        driver.manage().window().maximize();
        
        // Set an implicit wait of 5 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
        
        // Open the sample Selenium page with multiple window links
        driver.get("https://www.selenium.dev/selenium/web/window_switching_tests/page_with_frame.html");
        
        // Click on the link that opens a new window
        driver.findElement(By.xpath("//*[@id=\"a-link-that-opens-a-new-window\"]")).click();
        
        // Store the current (parent) window handle
        String w = driver.getWindowHandle();
        
        // Get handles of all open windows (parent + child)
        Set<String> windows = driver.getWindowHandles();
        
        // Iterate through all window handles
        for (String s : windows) {
        	
            // Switch to each window
            driver.switchTo().window(s);
            
            // Get some element text from the current window
            WebElement ele = driver.findElement(By.xpath("/html/body/div"));
           
            // Print the text of the element
            System.out.println("Child tab Content: " + ele.getText());
        }
        
     // Switch back to the parent window
        driver.switchTo().window(w);
        
        // Print the parent window title
        System.out.println("Back to Parent Window: " + driver.getTitle());
	}

}
