
package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    @DataProvider(name = "emailData")
    public Object[][] getEmailData() {

        return new Object[][] {
            {"rahul@gmail.com"},
            {"test@yahoo.com"},
            {"invalid-email"},
            {"test@"}
        };
    }

    @Test(dataProvider = "emailData")
    public void verifyEmailInput(String emailValue) {

        WebElement email = driver.findElement(
        		By.xpath("//*[@id='email']")
        );

        email.sendKeys(emailValue);

        Assert.assertEquals(
                email.getAttribute("value"),
                emailValue
        );

        System.out.println("Email tested: " + emailValue);
    }
}