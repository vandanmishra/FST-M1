import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity6 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new FirefoxDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("http://alchemy.hguy.co/orangehrm");

        // Login
        driver.findElement(By.id("txtUsername")).sendKeys("orange");
        driver.findElement(By.id("txtPassword")).sendKeys("orangepassword123");
        driver.findElement(By.id("btnLogin")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("welcome")));
    }

    @Test
    public void verifyDirectoryMenu() {
        // Directory menu item in the navigation menu
        WebElement directory = driver.findElement(By.id("menu_directory_viewDirectory"));

        // Check it is visible and clickable
        Assert.assertTrue(directory.isDisplayed(), "Directory menu is not visible");
        Assert.assertTrue(directory.isEnabled(), "Directory menu is not clickable");
        wait.until(ExpectedConditions.elementToBeClickable(directory)).click();

        // Check the heading of the page
        String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='head']/h1"))).getText();
        System.out.println("Page heading: " + heading);
        Assert.assertEquals(heading, "Search Directory");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
