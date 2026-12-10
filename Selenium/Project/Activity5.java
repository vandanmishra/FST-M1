import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity5 {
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
    public void editMyInfo() {
        // Open My Info
        driver.findElement(By.id("menu_pim_viewMyDetails")).click();

        // Click Edit
        wait.until(ExpectedConditions.elementToBeClickable(By.id("btnSave"))).click();

        // Name
        WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(By.id("personal_txtEmpFirstName")));
        firstName.clear();
        firstName.sendKeys("Vandan");
        WebElement lastName = driver.findElement(By.id("personal_txtEmpLastName"));
        lastName.clear();
        lastName.sendKeys("Mishra");

        // Gender - Male
        driver.findElement(By.id("personal_optGender_1")).click();

        // Nationality
        Select nationality = new Select(driver.findElement(By.id("personal_cmbNation")));
        nationality.selectByVisibleText("Indian");

        // Date of birth
        WebElement dob = driver.findElement(By.id("personal_DOB"));
        dob.clear();
        dob.sendKeys("1992-08-15");
        dob.sendKeys(Keys.TAB);

        // Save
        driver.findElement(By.id("btnSave")).click();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.message.success")));
        System.out.println("Message: " + message.getText());
        Assert.assertTrue(message.getText().contains("Successfully Saved"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
