package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DropdownwithoutSelectTag {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement selectGray =driver.findElement(By.xpath("//div[text()='Select Option']"));
        selectGray.click();
        Thread.sleep(2000);

        List<WebElement> optionGray =driver.findElements(By.xpath("//div[contains(@id,'react-select-2-option')]"));
        Thread.sleep(5000);

        optionGray.forEach(ele->System.out.println(ele.getText()));


    }
}
