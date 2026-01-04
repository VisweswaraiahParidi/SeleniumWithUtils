package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Crickinfo {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver= new ChromeDriver();
        driver.get("https://www.espncricinfo.com/series/sri-lanka-women-tour-of-india-2025-26-1513733/india-women-vs-sri-lanka-women-3rd-t20i-1513737/full-scorecard");

        driver.manage().window().maximize();
        Thread.sleep(2000);
        String batmanName = "Imesha Dulani";
        String wicketTaker=driver.findElement(By.xpath("//span[text()='"+batmanName+"']/ancestor::td/following-sibling::td//span")).getText();

        List<WebElement> runs = driver.findElements(By.xpath("//span[text()='"+batmanName+"']/ancestor::td/following-sibling::td[contains(@class,'text-right')]"));

        System.out.println("Wicket Taker of "+ batmanName + " is: " + wicketTaker);
        runs.forEach(run -> System.out.print("  " +run.getText()));


    }
}
