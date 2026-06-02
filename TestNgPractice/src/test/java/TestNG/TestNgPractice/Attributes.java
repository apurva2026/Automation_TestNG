package TestNG.TestNgPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Attributes {

    WebDriver driver;

    // description -> Used to explain what the test method does
    // priority -> Used to set execution order
    @Test(description = "Open Google Browser",priority = 1)
                    
  
    public void openBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.google.com");

        System.out.println("Google Browser Opened");
    }

    // timeOut -> Test method must execute within given time
    // priority -> Executes after openBrowser()
    @Test(
        timeOut = 5000,
        priority = 2
    )
    public void verifyTitle() {

        String actualTitle = driver.getTitle();
        String expectedTitle = "Google";

        // assertEquals -> Verifies actual result and expected result are same
        Assert.assertEquals(actualTitle, expectedTitle);

        System.out.println("Title Verified Successfully");
    }

    // dependsOnMethods -> This method runs only if verifyTitle() passes
    // priority -> Execution order
    @Test(dependsOnMethods = {"verifyTitle"}, priority = 3)
           
           
    public void homePage() {

        String currentURL = driver.getCurrentUrl();

        // assertTrue -> Verifies condition is true
        Assert.assertTrue(currentURL.contains("google"));
                
        System.out.println("Home Page Verified");
    }

    // enabled -> true means test will run, false means skipped
    // priority -> Executes last
    @Test(enabled = true,priority = 4)
            
            
    public void closeBrowser() {

        // assertNotNull -> Checks object is not null
        Assert.assertNotNull(driver);

        driver.quit();

        System.out.println("Browser Closed");
    }
}