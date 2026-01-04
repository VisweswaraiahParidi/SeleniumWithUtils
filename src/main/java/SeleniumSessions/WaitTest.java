package SeleniumSessions;

import SeleniumSessions.Wait.WaitSession;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        By searchBox = By.name("q");

        WaitSession wait = new WaitSession(driver);
        wait.waitforElementPresence(searchBox, 10).sendKeys("Selenium WebDriver");

    }
}
