package TestNG.TestNgPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRMLogin {

    WebDriver driver;

    @Test
    public void loginTestCase() throws InterruptedException {

        // Launch Browser
        driver = new ChromeDriver();

        // Maximize Browser
        driver.manage().window().maximize();

        // Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
               

        // Open OrangeHRM Website
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Wait for page load
        Thread.sleep(2000);

        // Username
        WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
                

        username.sendKeys("Admin");

        // Password
        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
                

        password.sendKeys("admin123");

        // Login Button
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
                

        loginBtn.click();

        // Wait after login
        Thread.sleep(3000);

        System.out.println("Login Successful");

        // Close Browser
        driver.quit();
    }
}
