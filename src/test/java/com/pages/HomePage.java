package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;

    // Locate 'Modules' link
    @FindBy(xpath = "//a[contains(text(),'Modules')]")
    private WebElement modulesLink;

    // Locate 'Repertoire Management Module' link
    @FindBy(xpath = "//a[contains(text(),'Repertoire Management Module')]")
    private WebElement repertoireModuleLink;

    // Constructor initializes PageFactory elements
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Open website
    public void openUrl(String url) {
        driver.get(url);
    }

    // Click on Modules then Repertoire Module
    public void navigateToRepertoireModule() {
        modulesLink.click();
        repertoireModuleLink.click();
    }
}
