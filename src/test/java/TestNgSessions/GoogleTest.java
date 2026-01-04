package TestNgSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {

    @Test(priority = 1)
    public void googleTitleTest() {
        String title = driver.getTitle();
        System.out.println("Google Title: " + title);
        Assert.assertEquals(title, "Google");
    }

    @Test(priority = 2)
    public void googleURLTest() {
        String url = driver.getCurrentUrl();
        System.out.println("Google URL: " + url);
        Assert.assertTrue(url.contains("google"));
    }

    @Test(priority = 3)
    public void googleSearchTest() {
        driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");
        driver.findElement(By.name("q")).submit();
        Assert.assertTrue(driver.getTitle().contains("Selenium"));
    }

}

