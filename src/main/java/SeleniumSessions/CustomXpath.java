package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomXpath {

    //xpath is the address of the element in the html dom structure
    //.//absolute xpath: starts with single slash /
    //html/body/div/div[2]/div/div/form/input[1]
    //relative xpath: starts with double slash //
    //htmltag[@attribute='value']

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");

        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

   // driver.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        By search = By.xpath("((//div[@class='navFooterLinkCol navAccessibility'])[last()]//li)[last()]");
        String text = driver.findElement(search).getText();

        if(text.equals("Help")) {
            System.out.println("Help is placed in correct place only");
        }
        else {
            System.out.println("Help is not placed in correct place");
        }
    }
}
