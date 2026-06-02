package TestNG.TestNgPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleLogin {

    @Test
    public void openGoogle() {

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        // Maximize Browser
        driver.manage().window().maximize();

        // Open Website
        driver.get("https://www.google.com");

        // Get Title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        // Close Browser
        driver.quit();
    }
}
