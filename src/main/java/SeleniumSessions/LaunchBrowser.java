package SeleniumSessions;

import SeleniumSessions.Utils.BrowserUtil;

public class LaunchBrowser {
    public static void main(String[] args) {
        System.out.println("Launch Browser Example");
BrowserUtil brUtil = new BrowserUtil();
        brUtil.launchBrowser("chrome");
        brUtil.getUrl("https://www.google.com");
        String title = brUtil.getPageTitle();
        System.out.println("Page Title: " + title);
        brUtil.quitBrowser();

    }
}
