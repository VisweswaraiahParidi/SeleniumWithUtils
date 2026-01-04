package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeysWithPauseConcept {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
        WebElement firstName = driver.findElement(By.cssSelector("#input-firstname"));

        String name = "Viswa Paridi";
        Actions actions = new Actions(driver);
        char c[] = name.toCharArray();

        for (int i = 0; i < c.length; i++) {
            actions.sendKeys(firstName, c[i] + " ").pause(200).build().perform();
        }

        driver.quit();
    }
}
