package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class PrintGoogleLanguages {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("Https://www.google.com/");

        List<WebElement> languages = driver.findElements(By.xpath("//div[@id='SIvCob']/a"));
        System.out.println("Total languages: " + languages.size());

        languages.forEach(lang -> System.out.println(lang.getText()));

    }
}
