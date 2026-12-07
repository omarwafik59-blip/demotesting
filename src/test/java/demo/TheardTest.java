package demo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

public class TheardTest {

    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (System.getenv("CI") != null) {

            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
    }

    @Test(groups = "regression")
    public void googleSearchTest() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.name("q"));

        Actions actions = new Actions(driver);

        actions.moveToElement(searchBox)
                .click()
                .sendKeys("automation testing tools")
                .keyDown(Keys.ENTER)
                .keyUp(Keys.ENTER)
                .build()
                .perform();

        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("automation"),
                "Google Search Test Failed"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}