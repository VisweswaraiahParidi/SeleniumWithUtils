package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://jqueryui.com/droppable/");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        Thread.sleep(5000);

        WebElement baseelement = driver.findElement(By.id("draggable"));
        WebElement targetelement = driver.findElement(By.id("droppable"));

        Actions actions = new Actions(driver);
        actions.dragAndDrop(baseelement, targetelement).perform();
    //    actions.clickAndHold(baseelement).moveToElement(targetelement).release().build().perform();


    }
}
