package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Headless {
    public static void main(String[] args) {
        System.out.println("Headless Browser Example");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Enable headless mode
        options.addArguments("--window-size=1920,1080"); // Set window size for headless mode

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("Page Title in Headless Mode: " + title);

        driver.quit();
    }
}



