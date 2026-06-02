package demo;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FourthTest {

    WebDriver driver;

    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");
    }

    @Test(priority = 1)
    public void login() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        driver.findElement(By.id("email"))
                .sendKeys("test@gmail.com");

        driver.findElement(By.id("pass"))
                .sendKeys("123456");

        driver.findElement(
                By.xpath("//button[@name='login']")
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        );

        Assert.assertTrue(
                driver.getPageSource()
                        .toLowerCase()
                        .contains("incorrect"),
                "Login Failed"
        );
    }

    @Test(priority = 2)
    public void createAccount()
            throws InterruptedException {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Create new account")
                )
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("day")
                )
        );

        Select day =
                new Select(
                        driver.findElement(By.id("day"))
                );

        day.selectByIndex(3);

        Select month =
                new Select(
                        driver.findElement(By.id("month"))
                );

        month.selectByVisibleText("Apr");

        Thread.sleep(5000);

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Sign Up"),
                "Create Account Failed"
        );
    }

    @Test(priority = 3)
    public void navigate() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Forgotten password?")
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("recover")
        );

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("recover"),
                "Navigation Failed"
        );
    }

    @AfterMethod
    public void teardown() {

        driver.quit();
    }
}