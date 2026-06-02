package TestNG.TestNgPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeAfterTest {

    WebDriver driver;

    // Before Test
    @BeforeTest
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");

        System.out.println("Browser Opened");
    }

    // Test Method
    @Test
    public void loginTest() throws InterruptedException {

        // Click Signup/Login
        driver.findElement(
                By.xpath("//a[normalize-space()='Signup / Login']"))
                .click();

        // Enter Email
        driver.findElement(
                By.xpath("//input[@data-qa='login-email']"))
                .sendKeys("apurva13@gmail.com");

        // Enter Password
        driver.findElement(
                By.xpath("//input[@placeholder='Password']"))
                .sendKeys("apurva123");

        // Click Login Button
        driver.findElement(
                By.xpath("//button[normalize-space()='Login']"))
                .click();

        Thread.sleep(3000);

        // Verify login success
        boolean status = driver.findElement(
                By.xpath("//a[contains(text(),'Logout')]"))
                .isDisplayed();

        System.out.println("Login Successful: " + status);
    }

    // After Test
    @AfterTest
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser Closed");
    }
}