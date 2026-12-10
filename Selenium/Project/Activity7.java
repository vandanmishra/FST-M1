import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity7 {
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
    public void addWorkExperience() {
        // Open My Info
        driver.findElement(By.id("menu_pim_viewMyDetails")).click();

        // Qualifications from the left side menu
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Qualifications"))).click();

        // Add work experience
        wait.until(ExpectedConditions.elementToBeClickable(By.id("addWorkExperience"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("experience_employer"))).sendKeys("IBM");
        driver.findElement(By.id("experience_jobtitle")).sendKeys("Automation Engineer");

        WebElement fromDate = driver.findElement(By.id("experience_from_date"));
        fromDate.clear();
        fromDate.sendKeys("2018-06-01");
        fromDate.sendKeys(Keys.TAB);

        WebElement toDate = driver.findElement(By.id("experience_to_date"));
        toDate.clear();
        toDate.sendKeys("2022-12-31");
        toDate.sendKeys(Keys.TAB);

        driver.findElement(By.id("experience_comments")).sendKeys("Selenium and API testing");

        // Save
        driver.findElement(By.id("btnWorkExpSave")).click();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.message.success")));
        System.out.println("Message: " + message.getText());
        Assert.assertTrue(message.getText().contains("Successfully Saved"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
