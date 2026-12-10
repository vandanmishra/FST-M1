import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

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

public class Activity8 {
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
    public void applyLeave() {
        // Leave date - next working day after a week
        LocalDate leaveDate = LocalDate.now().plusDays(7);
        while (leaveDate.getDayOfWeek() == DayOfWeek.SATURDAY || leaveDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
            leaveDate = leaveDate.plusDays(1);
        }
        String date = leaveDate.toString();

        // Dashboard - Apply Leave
        driver.findElement(By.id("menu_dashboard_index")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Apply Leave']"))).click();

        // Leave type
        Select leaveType = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("applyleave_txtLeaveType"))));
        leaveType.selectByIndex(1);
        System.out.println("Leave type: " + leaveType.getFirstSelectedOption().getText());

        // Duration of the leave
        WebElement fromDate = driver.findElement(By.id("applyleave_txtFromDate"));
        fromDate.clear();
        fromDate.sendKeys(date);
        fromDate.sendKeys(Keys.TAB);

        WebElement toDate = driver.findElement(By.id("applyleave_txtToDate"));
        toDate.clear();
        toDate.sendKeys(date);
        toDate.sendKeys(Keys.TAB);

        driver.findElement(By.id("applyleave_txtComment")).sendKeys("Personal work");

        // Apply
        driver.findElement(By.id("applyBtn")).click();

        // If leave balance is not enough a confirm box comes up
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.message.success")),
                ExpectedConditions.visibilityOfElementLocated(By.id("confirmOkButton"))));
        List<WebElement> confirm = driver.findElements(By.id("confirmOkButton"));
        if (!confirm.isEmpty() && confirm.get(0).isDisplayed()) {
            confirm.get(0).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.message.success")));
        }

        // My Leave page
        driver.findElement(By.id("menu_leave_viewLeaveModule")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("menu_leave_viewMyLeaveList"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultTable")));

        // Status of the leave applied
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='resultTable']/tbody/tr"));
        String status = null;
        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() > 5 && cols.get(0).getText().contains(date)) {
                status = cols.get(5).getText();
                break;
            }
        }
        System.out.println("Leave on " + date + " - Status: " + status);
        Assert.assertNotNull(status, "Leave not found in My Leave list");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
