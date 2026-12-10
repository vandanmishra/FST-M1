import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Activity1 {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("http://alchemy.hguy.co/orangehrm");
    }

    @Test
    public void verifyTitle() {
        // Get the title of the page
        String title = driver.getTitle();
        System.out.println("Title of the page: " + title);

        // Title should be exactly OrangeHRM
        Assert.assertEquals(title, "OrangeHRM");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
