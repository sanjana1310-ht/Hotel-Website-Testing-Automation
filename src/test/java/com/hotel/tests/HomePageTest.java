
package com.hotel.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyPageTitle() {

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertFalse(title.isEmpty());
    }

    @Test(priority = 2)
    public void verifyWebsiteURL() {

        String url = driver.getCurrentUrl();

        System.out.println("Website URL: " + url);

        Assert.assertTrue(url.contains("automationintesting"));
    }

    @Test(priority = 3)
    public void verifyContactSection() {

        boolean contactDisplayed = driver.findElement(
                By.id("contact")
        ).isDisplayed();

        Assert.assertTrue(contactDisplayed);

        System.out.println("Contact section verified");
    }
}