package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MessageFormTest extends BaseTest {

    @Test
    public void enterSubject() {

        WebElement subject = driver.findElement(
        		By.xpath("//*[@id='subject']")
        );

        subject.sendKeys("Hotel Enquiry");

        Assert.assertEquals(
                subject.getAttribute("value"),
                "Hotel Enquiry"
        );

        System.out.println("Subject entered successfully");
    }

    @Test
    public void enterMessage() {

        WebElement message = driver.findElement(
        		By.xpath("//*[@id='description']")
        );

        message.sendKeys("I want to know more about hotel facilities.");

        Assert.assertEquals(
                message.getAttribute("value"),
                "I want to know more about hotel facilities."
        );

        System.out.println("Message entered successfully");
    }
}