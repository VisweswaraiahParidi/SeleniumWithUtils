package SeleniumSessions.Utils;

import SeleniumSessions.CustomException.FrameworkException;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ElementUtil {
    private final WebDriver driver;
    Actions actions;

    public ElementUtil(WebDriver driver) {
        this.driver = driver;
    }

    public void doSendKeys(By locator, String value) {
        if (value == null || value.isEmpty()) {
            System.out.println("Value is null so cannot send to the element: " + locator);
            throw new FrameworkException("VALUE_IS_NULL");
        }
        getElement(locator).sendKeys(value);
    }

    public WebElement getElement(By locator) {

        WebElement element = null;
        try {
            element = driver.findElement(locator);
        } catch (NoSuchElementException e) {
            System.out.println("Element is not found with this locator: " + locator);
            e.printStackTrace();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            element = driver.findElement(locator);
        }
        return element;
    }

    public void doClick(By locator) {
        getElement(locator).click();
    }

    public String getText(By locator) {
        String eleTxt = getElement(locator).getText();
        System.out.println("Element text is: " + eleTxt);
        return eleTxt;
    }

    public boolean checkElementDisplayed(By locator) {
        boolean isDisplayed = getElement(locator).isDisplayed();
        System.out.println("Is element displayed: " + isDisplayed);
        return isDisplayed;
    }

    public String getAttribute(By locator, String attributeName) {
        String attrValue = getElement(locator).getAttribute(attributeName);
        System.out.println("Attribute value of " + attributeName + " is: " + attrValue);
        return attrValue;
    }

    public boolean isElementEnabled(By locator) {
        boolean isEnabled = getElement(locator).isEnabled();
        System.out.println("Is element enabled: " + isEnabled);
        return isEnabled;
    }

    public String getValueAttribute(By locator) {
        String value = getElement(locator).getAttribute("value");
        System.out.println("Value attribute is: " + value);
        return value;
    }

    public List<WebElement> getElements(By locator) {
        int elementsCount = driver.findElements(locator).size();
        List<WebElement> element = driver.findElements(locator);
        System.out.println("Number of elements found: " + elementsCount);
        return element;
    }

    public int getElementsCount(By locator) {
        int elementsCount = driver.findElements(locator).size();
        System.out.println("Number of elements found: " + elementsCount);
        return elementsCount;
    }

    public List<String> getElementTextList(By locator) {
        List<WebElement> eleList = getElements(locator);
        List<String> text = new ArrayList<>();
        for (WebElement e : eleList) {
            String eleText = e.getText();
            if (!e.getText().isEmpty()) {
                text.add(eleText);
            }
        }
        return text;
    }

    public List<String> getElementAttributeList(By locator, String attributeName) {
        List<WebElement> eleList = getElements(locator);
        List<String> attrList = new ArrayList<>();
        for (WebElement e : eleList) {
            String attrValue = e.getAttribute(attributeName);
            if (!attrValue.isEmpty()) {
                attrList.add(attrValue);
            }
        }
        System.out.println("Attribute values are: " + attrList);
        return attrList;
    }

    public String getAmazonFooterText(String footerText) {
        String text = driver.findElement(By.xpath("//a[text()='" + footerText + "']/ancestor::div[@class='navFooterLinkCol navAccessibility']/div")).getText();
        return text;
    }

    public void clickonElement(By locator, String elementText) {

        List<WebElement> elements = getElements(locator);
        for (WebElement e : elements) {
            System.out.println("Total links available: " + elements.size());
            String text = e.getText();
            System.out.println();
            if (text.equals(elementText)) {
                e.click();
                break;
            }
        }
    }

    public void checkPolidrom(String input) {
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }
        if (input.equals(reversed)) {
            System.out.println(input + " is a palindrome");
        } else {
            System.out.println(input + " is not a palindrome");
        }
    }

    public void doSearch(By locator, By loc, String searchKey, String suggestion) throws InterruptedException {
        if (searchKey == null || searchKey.isEmpty()) {
            System.out.println("Search key is null so cannot perform search operation on the element: " + locator);
            throw new FrameworkException("SEARCH_KEY_IS_NULL");
        }
        doSendKeys(locator, searchKey);
        Thread.sleep(2000);
        List<WebElement> list = getElements(loc);
        System.out.println("Total suggestions: " + list.size());
        for (WebElement e : list) {
            System.out.println(e.getText());
            if (e.getText().contains(suggestion)) {
                e.click();
                break;
            }
        }
    }

    public void forignHeattoCelsiusConversion(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println(fahrenheit + " degree Fahrenheit is equal to " + celsius + " degree Celsius.");
    }

    public void sortArrayindecendingOrder(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }
        Collections.sort(list);
        System.out.println("Array in ascending order: " + list);
    }

    /***DROPDOWN UTILITIES***/
    public void selectfromDropDownByValue(By locator, String value) {
        if (value == null || value.isEmpty()) {
            System.out.println("Value is null so cannot select from dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_VALUE_IS_NULL");
        }
        Select select = new Select(getElement(locator));
        select.selectByVisibleText(value);
    }

    public void selectfromDropDownByIndex(By locator, int index) {
        if (index < 0) {
            System.out.println("Index cannot be negative for dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_INDEX_IS_INVALID");
        }
        Select select = new Select(getElement(locator));
        select.selectByIndex(index);
    }

    public void selectfromDropDownByVisibleText(By locator, String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Visible text is null so cannot select from dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_VISIBLE_TEXT_IS_NULL");
        }
        Select select = new Select(getElement(locator));
        select.selectByVisibleText(text);
    }

    public void selectfromDropDownByContainsText(By locator, String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Visible text is null so cannot select from dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_CONTAINS_TEXT_IS_NULL");
        }
        Select select = new Select(getElement(locator));
        select.selectByContainsVisibleText(text);
    }

    public List<String> getDropDownTextList(By locator) {
        Select select = new Select(getElement(locator));
        List<WebElement> selectOptions = select.getOptions();
        List<String> optionsText = new ArrayList<String>();
        for (WebElement e : selectOptions) {
            optionsText.add(e.getText());
        }
        return optionsText;
    }

    public int getSelectOptionsCount(By locator) {
        Select select = new Select(getElement(locator));
        List<WebElement> selectOptions = select.getOptions();
        System.out.println("Total options in the dropdown are: " + selectOptions.size());
        return selectOptions.size();
    }

    public void doSelectClassDropDownWithoutSelectClass(By locator, String dropDownvalue) {
        if (dropDownvalue == null || dropDownvalue.isEmpty()) {
            System.out.println("Value is null so cannot select from dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_VALUE_IS_NULL");
        }
        Select select = new Select(getElement(locator));
        List<WebElement> optionsList = select.getOptions();
        System.out.println("Total options in the dropdown are: " + optionsList.size());
        for (WebElement e : optionsList) {
            String text = e.getText();
            System.out.println(text);
            if (text.equals(dropDownvalue)) {
                e.click();
                break;
            }
        }
    }

    public void doSlectElimentwithoutusingslectElement(By locator, String value) {
        if (value == null || value.isEmpty()) {
            System.out.println("Value is null so cannot select from dropdown element: " + locator);
            throw new FrameworkException("DROPDOWN_VALUE_IS_NULL");
        }
        List<WebElement> optionsList = getElements(locator);
        System.out.println("Total options in the dropdown are: " + optionsList.size());
        for (WebElement e : optionsList) {
            String text = e.getText();
            System.out.println(text);
            if (text.equals(value)) {
                e.click();
                break;
            }
        }
    }

    /***ACTIONS CLASS UTILITIES***/

    public void selectRightClickOption(By locator, String option) {
        actions = new Actions(driver);
        actions.contextClick(getElement(locator)).perform();
        By optionlocator = By.xpath("//*[text()='" + option + "']");
        doClick(optionlocator);
    }

    public void mouseHover(By locator) {
        actions = new Actions(driver);
        actions.moveToElement(getElement(locator)).perform();
    }

    public void twoLevelMenuHandling(By parentMenu, By childMenu) throws InterruptedException {
        actions = new Actions(driver);
        actions.moveToElement(getElement(parentMenu)).perform();
        Thread.sleep(1000);
        doClick(childMenu);
    }

    public void threeLevelMenuHandling(By parentMenu, By childMenu, By subChildMenu) throws InterruptedException {
        actions = new Actions(driver);
        actions.moveToElement(getElement(parentMenu)).perform();
        Thread.sleep(1000);
        actions.moveToElement(getElement(childMenu)).perform();
        Thread.sleep(1000);
        doClick(subChildMenu);
    }

    public void doSendKeysUsingActions(By locator, String value) {
        if (value == null || value.isEmpty()) {
            System.out.println("Value is null so cannot send to the element: " + locator);
            throw new FrameworkException("VALUE_IS_NULL");
        }
        actions = new Actions(driver);
        actions.sendKeys(getElement(locator), value).perform();
    }

    public void doClickUsingActions(By locator) {
        actions = new Actions(driver);
        actions.click(getElement(locator)).perform();
    }

}
