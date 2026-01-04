package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ContextClick {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        Thread.sleep(2000);
        WebElement ele = driver.findElement(By.xpath("//span[text()='right click me']"));

        Actions actions = new Actions(driver);
        actions.contextClick(ele).perform();

        List<WebElement> checkOptions = driver.findElements(By.cssSelector("ul.context-menu-list.context-menu-root>li span"));
        checkOptions.forEach(elemts -> System.out.println(elemts.getText()));
        for (WebElement e : checkOptions) {
            String text = e.getText();
            if (text.equals("Copy")) {
                e.click();
                break;
            }
        }
    }
}
