package v7;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

/* 
 * Assertions are used to validate test results.
 * If an assertion fails, the test is marked as FAILED.
 * If all assertions pass, the test is PASSED.
*/

public class AssertionTest {
	
	@Test
	public void testGoogleTitleAndSearchBox() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com");
		
		// Assertion 1: Page title must be "Google"
		String acutalTitle = driver.getTitle();
		Assert.assertEquals(acutalTitle, "Google", "❌ Page title mismatch!"); // it checks equality
		
		// Assertion 2: Search box should be displayed
        boolean searchBoxVisible = driver.findElement(By.name("q")).isDisplayed();
        Assert.assertTrue(searchBoxVisible, "❌ Search box is not visible!"); // → checks condition is true.
        
        //Assert.assertTrue(condition) → checks condition is true.
        //Assert.assertFalse(condition) → checks condition is false.

        System.out.println("✅ All assertions passed, test successful");

        driver.quit();
	}

}
