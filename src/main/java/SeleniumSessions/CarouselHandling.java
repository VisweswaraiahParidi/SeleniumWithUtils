package SeleniumSessions;

import SeleniumSessions.JavaScriptUtils.JavaScriptUtil;
import SeleniumSessions.Wait.WaitSession;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class CarouselHandling {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
        driver.get("https://www.noon.com/uae-en/");
        driver.manage().window().maximize();
        Thread.sleep(30000);
        jsUtil.scrollPageDown("1200");
        List<WebElement> recommendedProducts = driver.findElements(By.xpath("//h2[text()='Recommended for you']/../..//following-sibling::div//div//h2[@data-qa='product-box-name']"));
        WebElement bt = driver.findElement(By.xpath("//h2[text()='Recommended for you']/../..//following-sibling::div//div//following-sibling::button[contains(@class,'nextButton')]"));
        while (bt.isDisplayed()) {
            recommendedProducts.forEach(ele -> System.out.println("Product are " + ele.getText()));
            bt.click();
        }
        driver.quit();
    }
}
