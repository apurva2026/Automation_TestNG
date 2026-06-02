package TestNG.TestNgPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DependOn {

    WebDriver driver;

    @Test
    public void openBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        System.out.println("Browser Opened");
    }

    // This method depends on openBrowser()
    @Test(dependsOnMethods = {"openBrowser"})
    public void openWebsite() {

        driver.get("https://www.google.com");

        System.out.println("Google Website Opened");
    }

    // This method depends on openWebsite()
    @Test(dependsOnMethods = {"openWebsite"})
    public void closeBrowser() {

        driver.quit();

        System.out.println("Browser Closed");
    }
}