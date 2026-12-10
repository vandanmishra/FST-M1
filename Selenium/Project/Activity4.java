import java.time.Duration;
import java.util.List;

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

public class Activity4 {
    WebDriver driver;
    WebDriverWait wait;

    String firstName = "Rohan";
    String lastName = "Sharma";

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
    public void addEmployee() {
        // Open PIM
        driver.findElement(By.id("menu_pim_viewPimModule")).click();

        // Click Add to add a new employee
        wait.until(ExpectedConditions.elementToBeClickable(By.id("btnAdd"))).click();

        // Fill the required fields
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName"))).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("btnSave")).click();

        // Personal details page opens after the employee is saved
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("personal_txtEmpFirstName")));

        // Go back to the employee list and search for the employee
        driver.findElement(By.id("menu_pim_viewPimModule")).click();
        driver.findElement(By.id("menu_pim_viewEmployeeList")).click();
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empsearch_employee_name_empName")));
        nameField.clear();
        nameField.sendKeys(firstName + " " + lastName);
        nameField.sendKeys(Keys.TAB);
        driver.findElement(By.id("searchBtn")).click();

        // Check the employee is listed in the results
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultTable")));
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='resultTable']/tbody/tr"));
        boolean found = false;
        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() > 3 && cols.get(2).getText().contains(firstName) && cols.get(3).getText().equals(lastName)) {
                System.out.println("Employee found: " + cols.get(1).getText() + " " + cols.get(2).getText() + " " + cols.get(3).getText());
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "Employee not found in the list");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
