import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity9 {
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
    public void printEmergencyContacts() {
        // Open My Info
        driver.findElement(By.id("menu_pim_viewMyDetails")).click();

        // Emergency Contacts from the left side menu
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Emergency Contacts"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("emgcontact_list")));

        // Column names
        List<WebElement> headers = driver.findElements(By.xpath("//table[@id='emgcontact_list']/thead/tr/th"));

        // Print every contact in the table
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='emgcontact_list']/tbody/tr"));
        System.out.println("Number of contacts: " + rows.size());
        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            StringBuilder contact = new StringBuilder();
            // First column is the checkbox
            for (int i = 1; i < cols.size(); i++) {
                String header = i < headers.size() ? headers.get(i).getText() : "";
                contact.append(header).append(": ").append(cols.get(i).getText()).append(" | ");
            }
            System.out.println(contact);
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
