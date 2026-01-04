package TestNgSessions;

import org.testng.Assert;
import org.testng.annotations.*;

public class TestNGBasics {
    // TestNG - is a testing framework, inspired from JUnit and NUnit but introducing some new functionalities that make it more powerful and easier to use, such as annotations, grouping, sequencing, parameterizing and parallel execution.
    // TestNG is designed to cover all categories of tests: unit, functional, end-to-end, integration, etc.

    @BeforeSuite
    public void connectWithDB() {
        System.out.println("Before Suite - connectWithDB");
    }

    @BeforeTest
    public void createUser() {
        System.out.println("Before Test - createUser");
    }

    @BeforeClass
    public void launchBrowser() {
        System.out.println("Before Class - launchBrowser");
    }

    @BeforeMethod
    public void login() {
        System.out.println("Before Method - login");
    }
    @Test
    public void googleTitleTest() {
        System.out.println("Test - googleTitleTest");
        Assert.assertEquals(100, 100);
    }
    @Test
    public void searchTest() {
        System.out.println("Test - searchTest");
        Assert.assertEquals("Selenium", "Selenium");
    }

    @Test
    public void googleLogoTest() {
        System.out.println("Test - googleLogoTest");
        Assert.assertTrue(true);
    }

    @AfterMethod
    public void logout() {
        System.out.println("After Method - logout");
    }

    @AfterClass
    public void closeBrowser() {
        System.out.println("After Class - closeBrowser");
    }
    @AfterTest
    public void deleteUser() {
        System.out.println("After Test - deleteUser");
    }
    @AfterSuite
    public void disconnectWithDB() {
        System.out.println("After Suite - disconnectWithDB");
    }
}
