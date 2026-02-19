package com.vipvape.pages;

import com.vipvape.utils.DriverManager;
import org.openqa.selenium.By;

public class HomePage {
    private static final By LOGO = By.cssSelector("a[href='https://vipvape.ca/']");
    private static final By SEARCH_FIELD = By.cssSelector("input.search-box-text");

    public void open(String url) {
        DriverManager.getDriver().get(url);
    }

    public String getTitle() {
        return DriverManager.getDriver().getTitle();
    }

    public String getCurrentUrl() {
        return DriverManager.getDriver().getCurrentUrl();
    }

    public boolean isLogoDisplayed() {
        return DriverManager.getDriver().findElement(LOGO).isDisplayed();
    }

    public boolean isSearchFieldDisplayed() {
        return DriverManager.getDriver().findElement(SEARCH_FIELD).isDisplayed();
    }
}
