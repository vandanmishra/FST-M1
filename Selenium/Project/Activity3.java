import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity3 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new FirefoxDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("http://alchemy.hguy.co/orangehrm");
    }

    @Test
    public void login() {
        // Enter username and password
        driver.findElement(By.id("txtUsername")).sendKeys("orange");
        driver.findElement(By.id("txtPassword")).sendKeys("orangepassword123");
        // Click on login
        driver.findElement(By.id("btnLogin")).click();

        // Homepage shows the welcome link and the dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("welcome")));
        String welcomeText = driver.findElement(By.id("welcome")).getText();
        System.out.println("Logged in: " + welcomeText);

        Assert.assertTrue(welcomeText.startsWith("Welcome"));
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
