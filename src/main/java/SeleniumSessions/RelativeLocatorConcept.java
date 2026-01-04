package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RelativeLocatorConcept {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.aqi.in/dashboard/canada");
        Thread.sleep(15000);
        driver.manage().window().maximize();
        WebElement element = driver.findElement(By.xpath("//p[contains(text(),'Banff')]"));

        String text = driver.findElement(with(By.xpath("//div[@class='aqi-level max-sm:col-start-2 h-fit flex items-center justify-center']")).toRightOf(element)).getText();
        System.out.println(text);
    }
}
