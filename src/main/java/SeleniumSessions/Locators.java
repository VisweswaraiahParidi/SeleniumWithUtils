package SeleniumSessions;

import SeleniumSessions.Utils.ElementUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

        By user_Name = By.id("input-email");
        By pass = By.id("input-password");
        By accountHeader = By.xpath("//div[@id='content']/h2[1]");

        ElementUtil eleUtil = new ElementUtil(driver);

        eleUtil.doSendKeys(user_Name, "viswa999@gmail.com");
        eleUtil.doSendKeys(pass, "V#@123456");
        eleUtil.getElement(By.cssSelector("input[type='submit']")).click();
        String text = eleUtil.getElement(accountHeader).getText();

        eleUtil.checkElementDisplayed(accountHeader);
        System.out.println(text);
        if (text.equals("My Account")) {
            System.out.println("Login is successful");
        } else {
            System.out.println("Login is not successful");
        }

        driver.quit();
    }
}
