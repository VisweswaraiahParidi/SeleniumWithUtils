package SeleniumSessions;

import SeleniumSessions.Wait.WaitSession;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckPageLoad {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.com/");
        driver.manage().window().maximize();

        String title = driver.getTitle();

        WaitSession waitSession = new WaitSession(driver);
        if (waitSession.isPageLoaded(10)) {
            System.out.println("page is loaded");
            System.out.println("title is: " + title);
        } else {
            System.out.println("page is not loaded");
        }

        driver.quit();


    }
}
