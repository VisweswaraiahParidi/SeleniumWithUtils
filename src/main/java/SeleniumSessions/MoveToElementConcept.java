package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementConcept {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.bigbasket.com/");
        driver.manage().window().maximize();

        Thread.sleep(2000);

       By basket = By.xpath("(//button[@type='button' and @aria-haspopup='menu']/div[contains(@class,'leading-none')]/span[contains(text(),'Shop by')])[2]");
        driver.findElement(basket).click();
        Thread.sleep(2000);
       By ele= By.xpath("(//a[contains(@href,'fashion')][normalize-space()='Fashion'])[2]");
       Thread.sleep(2000);
        WebElement fashion=driver.findElement(ele);
        Actions actions = new Actions(driver);
        actions.moveToElement(fashion).build().perform();
        actions.moveToElement(fashion).click().build().perform();

    }
}
