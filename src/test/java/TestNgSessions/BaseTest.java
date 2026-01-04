package TestNgSessions;

import SeleniumSessions.CustomException.FrameworkException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseTest {
    WebDriver driver;
    ChromeOptions co;
    FirefoxOptions fo;
    EdgeOptions eo;

    @Parameters({"browser", "url", "headless"})
    @BeforeTest
    public void setup(String browserName, String url, String headless) throws InterruptedException {
        // Setup code for Google tests

        System.out.println("Launching browser: " + browserName);

        switch (browserName.toLowerCase()) {
            case "chrome":
                System.out.println("Launching Chrome browser");
                co = new ChromeOptions();
                if (Boolean.parseBoolean(headless)) {
                    co.addArguments("--headless=new");
                }
                driver = new ChromeDriver(co);
                break;
            case "firefox":
                System.out.println("Launching Firefox browser");
                fo = new FirefoxOptions();
                if (Boolean.parseBoolean(headless)) {
                    fo.addArguments("--headless");
                }
                driver = new FirefoxDriver(fo);
                break;
            case "edge":
                System.out.println("Launching Edge browser");
                eo = new EdgeOptions();
                if (Boolean.parseBoolean(headless)) {
                    eo.addArguments("--headless=new");
                }
                driver = new EdgeDriver(eo);
                break;
            default:
                System.out.println("Please pass the correct browser name: " + browserName);
                throw new FrameworkException("NO BROWSER FOUND EXCEPTION");
        }

        driver.get(url);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void tearDown() {
        // Teardown code for Google tests
        if (driver != null) {
            driver.quit();
        }
    }
}
