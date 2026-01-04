package SeleniumSessions;

import SeleniumSessions.Utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinksConcept {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

        By user_Name = By.id("input-email");
        By pass = By.id("input-password");
        By accountHeader = By.xpath("//div[@id='content']/h2[1]");
        By links = By.xpath("//div[@class='list-group']//a");

        ElementUtil eleUtil = new ElementUtil(driver);

        eleUtil.doSendKeys(user_Name, "viswa999@gmail.com");
        eleUtil.doSendKeys(pass, "V#@123456");
        eleUtil.getElement(By.cssSelector("input[type='submit']")).click();

        eleUtil.getElements(links).forEach(link -> System.out.println(link.getText()));

        eleUtil.getElementTextList(links).forEach(System.out::println);
        driver.quit();
    }
}
