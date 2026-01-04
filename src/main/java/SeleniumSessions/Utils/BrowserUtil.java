package SeleniumSessions.Utils;

import SeleniumSessions.CustomException.FrameworkException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class BrowserUtil {

   private WebDriver driver;

    public void launchBrowser(String browserName) {
        System.out.println("Launching browser: " + browserName);

        if (browserName == null || browserName.isEmpty()) {
            System.out.println("Please pass the correct browser name: " + browserName);
            throw new FrameworkException("BROWSER NAME IS NULL OR EMPTY");
        }
        switch (browserName.toLowerCase()) {
            case "chrome":
                System.out.println("Launching Chrome browser");
                driver = new ChromeDriver();
                break;
            case "firefox":
                System.out.println("Launching Firefox browser");
                driver = new FirefoxDriver();
                break;
            case "safari":
                System.out.println("Launching Safari browser");
                driver = new SafariDriver();
                break;
            default:
                System.out.println("Please pass the correct browser name: " + browserName);
                throw new FrameworkException("NO BROWSER FOUND EXCEPTION");
        }
    }
    public void getUrl(String url) {
        if (url == null || url.isEmpty()) {
            System.out.println("URL is null or empty: " + url);
            throw new FrameworkException("URL IS NULL OR EMPTY");
        }
        System.out.println("Navigating to URL: " + url);
        driver.get(url);
    }
    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getPageUrl() {
        return driver.getCurrentUrl();
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully.");
        } else {
            System.out.println("Driver is null, cannot quit browser.");
        }
    }

    public void navigateBack() {
        if (driver != null) {
            driver.navigate().back();
            System.out.println("Navigated back.");
        } else {
            System.out.println("Driver is null, cannot navigate back.");
        }
    }

    public void navigateForward() {
        if (driver != null) {
            driver.navigate().forward();
            System.out.println("Navigated forward.");
        } else {
            System.out.println("Driver is null, cannot navigate forward.");
        }
    }

    public void refreshPage() {
        if (driver != null) {
            driver.navigate().refresh();
            System.out.println("Page refreshed.");
        } else {
            System.out.println("Driver is null, cannot refresh page.");
        }
    }

    public void gotoUrl(String url) throws MalformedURLException {
        if (driver != null) {
            driver.navigate().to(new URL(url));
            System.out.println("Navigated to URL: " + url);
        } else {
            System.out.println("Driver is null, cannot navigate to URL.");
        }
    }
}
