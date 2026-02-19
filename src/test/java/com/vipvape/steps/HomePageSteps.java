package com.vipvape.steps;

import com.vipvape.pages.HomePage;
import com.vipvape.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class HomePageSteps {
    private final HomePage homePage = new HomePage();

    @Given("the user opens the VIP Vape homepage")
    public void openVipVapeHomePage() {
        homePage.open(ConfigReader.get("base.url"));
    }

    @Then("the page title should contain {string}")
    public void validatePageTitleContains(String expectedText) {
        Assert.assertTrue("Title did not contain expected text.",
                homePage.getTitle().toLowerCase().contains(expectedText.toLowerCase()));
    }

    @Then("the current URL should contain {string}")
    public void validateCurrentUrlContains(String expectedText) {
        Assert.assertTrue("URL did not contain expected text.",
                homePage.getCurrentUrl().toLowerCase().contains(expectedText.toLowerCase()));
    }

    @Then("the homepage logo and search bar should be visible")
    public void validateHeaderElements() {
        Assert.assertTrue("Logo was not visible.", homePage.isLogoDisplayed());
        Assert.assertTrue("Search field was not visible.", homePage.isSearchFieldDisplayed());
    }
}
