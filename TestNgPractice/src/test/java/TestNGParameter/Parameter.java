package TestNGParameter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {

    WebDriver driver;

    // @Parameters -> Used to pass value from testng.xml
    @Test
    @Parameters({"url"})
    public void openWebsite(String websiteURL) {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(websiteURL);

        System.out.println("Website Opened: " + websiteURL);

        driver.quit();
    }
}
