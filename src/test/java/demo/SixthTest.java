package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.utilities.TestListener;

@Listeners(com.utilities.TestListener.class)

public class SixthTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        if (System.getenv("CI") != null) {

            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);

        TestListener.driver = driver;

        driver.get("https://www.google.com/");
    }

    @Test
    public void testGoogleTitle() {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Google");
    }

    @AfterMethod
    public void teardown() {

        driver.quit();
    }
}