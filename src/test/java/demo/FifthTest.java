package demo;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FifthTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");
    }

    @Test(dataProvider = "loginData")
    public void login(String username,
                      String password)
            throws InterruptedException {

        System.out.println("Username: " + username);

        System.out.println("Password: " + password);

        Thread.sleep(2000);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][]{

                {"jagadish@gmail.com", "12345"},

                {"jagadish@", "123456"},

                {"jagadish.com", "password"}

        };
    }

    @AfterMethod
    public void teardown() {

        driver.quit();
    }
}