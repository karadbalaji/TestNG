package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


public class Demo {
    public static WebDriver driver;

    @BeforeMethod
    public static void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
    }


    @Test(groups = {"smoke"})
    public void demoTest() throws InterruptedException {

        setUp();
        // lauchUrl();
        WebElement firstAlert = driver.findElement(By.id("alert"));
        firstAlert.click();

        driver.switchTo().alert();
        Thread.sleep(2000);

        // before accepting checking the text  and aserting
        String textAlert = driver.switchTo().alert().getText();
        String expectedText = "cheese";
        Assert.assertEquals(textAlert, expectedText, textAlert + " <<>>Text is not matching <<>> " + expectedText);
        driver.switchTo().alert().accept();
        Thread.sleep(2000);


    }

    @AfterMethod
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("methpd executed");
    }

}




