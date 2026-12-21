
package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactFormTest extends BaseTest {

    @Test(priority = 1)
    public void verifyContactForm() {

        WebElement contact = driver.findElement(
                By.id("contact")
        );

        Assert.assertTrue(contact.isDisplayed());

        System.out.println("Contact form displayed");
    }

    @Test(priority = 2)
    public void enterName() {

        WebElement name = driver.findElement(
        		By.xpath("//*[@id='name']")
        );

        name.sendKeys("Rahul Sharma");

        Assert.assertEquals(
                name.getAttribute("value"),
                "Rahul Sharma"
        );

        System.out.println("Name entered successfully");
    }
    

    @Test(priority = 3)
    public void enterEmail() {

        WebElement email = driver.findElement(
        		By.xpath("//*[@id='email']")
        );

        email.sendKeys("rahul@gmail.com");

        Assert.assertEquals(
                email.getAttribute("value"),
                "rahul@gmail.com"
        );

        System.out.println("Email entered successfully");
    }

    @Test(priority = 4)
    public void enterPhone() {

        WebElement phone = driver.findElement(
        		By.xpath("//*[@id='phone']")
        );

        phone.sendKeys("9876543210");

        Assert.assertEquals(
                phone.getAttribute("value"),
                "9876543210"
        );

        System.out.println("Phone entered successfully");
    }
}
