package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.RepertoireModulePage;

public class MatchingEngineTest extends BaseTest {

    @Test
    public void testSupportedProductsList() {
        HomePage homePage = new HomePage(driver);
        RepertoireModulePage modulePage = new RepertoireModulePage(driver);

        // Navigate to homepage and then to the repertoire module page
        homePage.openUrl("https://www.matchingengine.com/");
        homePage.navigateToRepertoireModule();

        // On module page, scroll and interact
        modulePage.scrollToAdditionalFeatures();
        modulePage.clickProductsSupported();

        // logs
        System.out.println(driver.getPageSource());

        // Validate
        Assert.assertTrue(modulePage.isProductsListDisplayed(), "Products list not found!");
    }
}
