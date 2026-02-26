package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleHomePage {

    WebDriver driver;
    WebDriverWait wait;

    private By searchBox = By.name("q");
    private By logo = By.cssSelector("img[alt='Google'], svg");

    public GoogleHomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logo)).isDisplayed();
    }

    public void search(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(searchBox)).sendKeys(text + Keys.ENTER);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}