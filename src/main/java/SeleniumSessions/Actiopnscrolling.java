package SeleniumSessions;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actiopnscrolling {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();

        WebElement help = driver.findElement(By.xpath("//a[text()='Help']"));
        // Scroll down the page using Action Method
        Actions actions = new Actions(driver);
//        actions.sendKeys(Keys.PAGE_DOWN).build().perform();
//        Thread.sleep(2000); // Pause for 2 seconds
//        actions.sendKeys(Keys.PAGE_DOWN).build().perform();

//        actions.sendKeys(Keys.COMMAND).sendKeys(Keys.END).build().perform(); // Scroll to the bottom of the page
        Thread.sleep(4000); // Pause for 2 seconds

        actions.scrollToElement(help).perform(); // Scroll to the Help element
        actions.click(help).perform(); // Click on the Help element
        // Close the browser
        driver.quit();

    }
}
