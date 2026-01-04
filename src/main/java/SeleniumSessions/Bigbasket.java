package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Bigbasket {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.bigbasket.com/");
        driver.manage().window().maximize();

        WebElement level1 = driver.findElement(By.xpath("//button[@id='headlessui-menu-button-:Ramkj6:']"));
        level1.click();
        Thread.sleep(2000);

        By ele= By.xpath("(//a[contains(@href,'fashion')][normalize-space()='Fashion'])[2]");
        Thread.sleep(2000);
        WebElement level2=driver.findElement(ele);

        Actions action = new Actions(driver);
        action.moveToElement(level2).perform();
        Thread.sleep(2000);

        By ele1 = By.xpath("//a[@href='/pc/fashion/mens-apparel/?nc=nb']");
        WebElement level3 = driver.findElement(ele1);
        Thread.sleep(2000);
        action.moveToElement(level3).click().build().perform();

    }
}
