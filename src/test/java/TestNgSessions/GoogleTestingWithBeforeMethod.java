package TestNgSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;

public class GoogleTestingWithBeforeMethod {
    WebDriver driver;


    @Test
    public void googleTitleTest() {
        String title = driver.getTitle();
        System.out.println("Google Title: " + title);
        Assert.assertEquals(title, "Google");
    }

    @Test
    public void googleURLTest() {
        String url = driver.getCurrentUrl();
        System.out.println("Google URL: " + url);
        Assert.assertTrue(url.contains("google"));
    }
    @Test
    public void googleSearchTest(){
        driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");
        driver.findElement(By.name("q")).submit();
        Assert.assertTrue(driver.getTitle().contains("Selenium"));
    }
    @AfterMethod
    public void tearDown() {
        // Teardown code for Google tests
        if (driver != null) {
            driver.quit();
        }
    }
}
