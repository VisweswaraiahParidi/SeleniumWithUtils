package SeleniumSessions;

import SeleniumSessions.Utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selectclass {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/orangehrm-30-day-trial/");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        //By options = By.id("Form_getForm_Country");
        By options = By.xpath("//select[@id='Form_getForm_Country']/option");
        //  WebElement country = driver.findElement(options);

        ElementUtil elementUtil = new ElementUtil(driver);
//        // elementUtil.selectfromDropDownByContainsText(options, "");
//        List<String> sele = elementUtil.getElementTextList(options);
//        sele.forEach(System.out::println);

        elementUtil.doSlectElimentwithoutusingslectElement(options, "India");

       // System.out.println("Options count is: " +elementUtil.getSelectOptionsCount(options));
        driver.quit();

    }}
