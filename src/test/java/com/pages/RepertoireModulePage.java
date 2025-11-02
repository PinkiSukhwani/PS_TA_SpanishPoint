package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class RepertoireModulePage {
    private WebDriver driver;

    // Locate Additional Features heading
    @FindBy(xpath = "//h2[contains(text(),'Additional Features')]")
    private WebElement additionalFeaturesHeading;

    // Locate Products Supported button
    @FindBy(xpath = "//span[contains(text(),'Products Supported')]")
    private WebElement productsSupportedButton;

    // Locate Products Supported section heading
    @FindBy(xpath = "//h3[contains(text(),'There are several types of Product Supported:')]")
    private WebElement productsListHeading;

    public RepertoireModulePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Scroll to Additional Features
    public void scrollToAdditionalFeatures() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", additionalFeaturesHeading);
    }

    // Click on Products Supported button (with wait)
    public void clickProductsSupported() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Make sure section is visible
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", productsSupportedButton);

        // Wait until visible then click using JS
        WebElement button = wait.until(ExpectedConditions.visibilityOf(productsSupportedButton));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    // Verify Products list heading appears
    public boolean isProductsListDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(productsListHeading));
            return productsListHeading.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
