package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class OrangeHrmPractice {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        String parentWindowID = driver.getWindowHandle();
        List<WebElement> links = driver.findElements(By.xpath("//div/a[@href]"));
        System.out.println("Total links: " + links.size());
        for (WebElement e : links) {
            e.click();
            Thread.sleep(2000);
            Set<String> handles = driver.getWindowHandles();
            Iterator<String> it = handles.iterator();
            while (it.hasNext()) {
                String handle = it.next();
                driver.switchTo().window(handle);
                String title = driver.getCurrentUrl();
                if (!handle.equals(parentWindowID)) {
                    System.out.println(title);
                    driver.close();
                }
                driver.switchTo().window(parentWindowID);
            }
        }
        driver.quit();
    }
}
