package SeleniumSessions;

import SeleniumSessions.Utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleText {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");

      By loc1 = By.name("q");


        By loc2 = By.xpath("//ul[@role='listbox']//li[@jsaction='click:.CLIENT;mouseover:.CLIENT']//div[@class='wM6W7d']//span");
                     //   (By.xpath("//ul[@role='listbox']//li[@jsaction='click:.CLIENT;mouseover:.CLIENT']//div[@class='wM6W7d']//span"));

       // System.out.println("Total suggestions: " + list.size());
        //list.forEach(link -> System.out.println(link.getText()));
//        for(WebElement e : list){
//            System.out.println(e.getText());
//            if(e.getText().equals("selenium interview questions for 6 years experience")){
//                e.click();
//                break;
//            }
//        }

        ElementUtil eleUtil = new ElementUtil(driver);
        eleUtil.doSearch(loc1, loc2,"selenium", "selenium interview questions");
    }
}
