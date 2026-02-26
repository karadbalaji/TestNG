package test;

import base.BaseTest;
import jdk.jfr.Enabled;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GoogleHomePage;
import pages.GoogleResultsPage;

public class GoogleTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyGoogleHomePageTitle() {
        GoogleHomePage home = new GoogleHomePage(driver, wait);
        Assert.assertEquals(home.getTitle(), "Google");
    }

    @Test(enabled=true)
    public void verifyGoogleLogoDisplayed() {
        GoogleHomePage home = new GoogleHomePage(driver, wait);
        Assert.assertTrue(home.isLogoDisplayed(), "Google logo not visible");
    }

    @Test(enabled=false)
    public void verifySearchFunctionality() {
        GoogleHomePage home = new GoogleHomePage(driver, wait);
        home.search("Selenium TestNG");

        GoogleResultsPage results = new GoogleResultsPage(driver, wait);
        Assert.assertTrue(results.areResultsDisplayed(), "Search results not displayed");
    }

    @Test(enabled = false)
    public void verifyResultsPageTitleContainsKeyword() {
        String keyword = "Automation Testing";
        GoogleHomePage home = new GoogleHomePage(driver, wait);
        home.search(keyword);

        GoogleResultsPage results = new GoogleResultsPage(driver, wait);
        Assert.assertTrue(
                results.getTitle().toLowerCase().contains(keyword.toLowerCase()),
                "Title does not contain search keyword"
        );
    }
}