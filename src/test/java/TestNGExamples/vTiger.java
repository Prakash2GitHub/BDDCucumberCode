package TestNGExamples;

import java.time.Duration;
import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
        import static org.testng.Assert.*;
        import org.openqa.selenium.*;
        import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;


public class vTiger {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void testUntitledTestCase() throws Exception {
        driver.get("http://localhost:100/");
        driver.findElement(By.name("user_name")).click();
        driver.findElement(By.name("user_name")).clear();
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).click();
        driver.findElement(By.name("user_password")).clear();
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
        driver.findElement(By.linkText("Leads")).click();
        driver.findElement(By.linkText("New Lead")).click();
        driver.findElement(By.name("lastname")).click();
        driver.findElement(By.name("lastname")).clear();
        driver.findElement(By.name("lastname")).sendKeys("Modi");
        driver.findElement(By.name("company")).click();
        driver.findElement(By.name("company")).clear();
        driver.findElement(By.name("company")).sendKeys("BJP");
        driver.findElement(By.xpath("//table[6]/tbody/tr/td/div/input")).click();
        driver.findElement(By.name("Edit")).click();
        driver.findElement(By.name("lastname")).click();
        driver.findElement(By.name("lastname")).clear();
        driver.findElement(By.name("lastname")).sendKeys("Modi1");
        driver.findElement(By.name("company")).click();
        driver.findElement(By.name("company")).clear();
        driver.findElement(By.name("company")).sendKeys("BJP1");
        driver.findElement(By.xpath("//table[6]/tbody/tr/td/div/input")).click();
        driver.findElement(By.xpath("//div[@id='tabcontent']/table/tbody/tr/td[12]")).click();
        driver.findElement(By.linkText("Leads")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).sendKeys("Modi1");
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("BJP1");
        driver.findElement(By.xpath("//td[7]/input[7]")).click();
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("");
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[2]/input")).sendKeys("");
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).sendKeys("Modi1");
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("BJP1");
        driver.findElement(By.xpath("//td[7]/input[7]")).click();
        driver.findElement(By.name("selected_id")).click();
        driver.findElement(By.xpath("//input[@value='Delete']")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).click();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).clear();
        driver.findElement(By.xpath("//table[3]/tbody/tr/td/table/tbody/tr/td[4]/input")).sendKeys("Modi1");
        driver.findElement(By.xpath("//td[6]/input")).click();
        driver.findElement(By.xpath("//td[6]/input")).clear();
        driver.findElement(By.xpath("//td[6]/input")).sendKeys("BJP1");
        driver.findElement(By.xpath("//td[7]/input[7]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create View'])[1]/following::td[1]")).click();
        driver.get("https://www.airtelxstream.in/movies/ek-anchaahi-jalan/SHEMAROOME_MOVIE_677bd835c47b7122e100004e?&showPlayback=true");
        driver.findElement(By.xpath("//div[@id='video-player']/div/div[3]/div/div")).click();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        String verificationErrorString = verificationErrors.toString();
        if (!"".equals(verificationErrorString)) {
            fail(verificationErrorString);
        }
    }

    private boolean isElementPresent(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    private String closeAlertAndGetItsText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            if (acceptNextAlert) {
                alert.accept();
            } else {
                alert.dismiss();
            }
            return alertText;
        } finally {
            acceptNextAlert = true;
        }
    }
}

