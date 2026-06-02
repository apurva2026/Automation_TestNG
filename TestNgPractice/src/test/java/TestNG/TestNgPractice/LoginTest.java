package TestNG.TestNgPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    @Test
    public void openBrowser() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        System.out.println("Browser Opened");
    }

    @Test
    public void openWebsite() {

        driver.get("https://www.google.com");

        System.out.println("Website Opened");
    }

    @Test
    public void closeBrowser() {

        driver.quit();

        System.out.println("Browser Closed");
    }
}