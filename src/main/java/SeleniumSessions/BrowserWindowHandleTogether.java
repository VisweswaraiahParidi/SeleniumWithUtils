package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class BrowserWindowHandleTogether {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        String parentWindowID = driver.getWindowHandle();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[contains(@href,'twitter')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'youtube')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'linkedin')]")).click();

        Thread.sleep(3000);
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();

        while (it.hasNext()) {
            String handle = it.next();
            driver.switchTo().window(handle);
            String title = driver.getCurrentUrl();
            System.out.println(title);
            if (!handle.equals(parentWindowID)) {
                driver.close();
            }
        }
        driver.switchTo().window(parentWindowID);
        System.out.println("Parent window title: " + driver.getTitle());
        driver.quit();
    }
}
