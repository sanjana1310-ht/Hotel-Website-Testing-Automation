
package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class RoomDetailsTest extends BaseTest {

    @Test(priority = 1)
    public void verifyRoomSection() {

        WebElement roomSection = driver.findElement(
                By.id("rooms")
        );

        Assert.assertTrue(roomSection.isDisplayed());

        System.out.println("Room section displayed");
    }

    @Test(priority = 2)
    public void verifyRoomImages() {

        List<WebElement> images = driver.findElements(
                By.cssSelector("#rooms img")
        );

        System.out.println("Total room images: " + images.size());

        Assert.assertTrue(images.size() > 0);
    }

    @Test(priority = 3)
    public void verifyRoomHeadings() {

        List<WebElement> headings = driver.findElements(
                By.tagName("h5")
        );

        System.out.println("Total H5 headings: " + headings.size());

        for (WebElement heading : headings) {
            System.out.println(heading.getText());
        }
    }
}
