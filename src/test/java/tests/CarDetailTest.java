package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

class CarDetailTest extends BaseTest {

    @Test
    void carDetailPageShowsSpecsColorsAndPrice() {
        driver.get(baseUrl);
        String name = driver.findElement(By.cssSelector(".card .nm")).getText();
        driver.findElement(By.cssSelector(".card .nm")).click();
        assertTrue(driver.getCurrentUrl().matches(".*/cars/\\d+"), driver.getCurrentUrl());
        assertEquals(name, driver.findElement(By.tagName("h1")).getText());
        assertTrue(driver.findElement(By.xpath("//h2[text()='Specifications']")).isDisplayed());
        assertTrue(driver.findElement(By.xpath("//h2[text()='Colors']")).isDisplayed());
        assertTrue(driver.findElements(By.cssSelector("dl.spec > div")).size() >= 8);
        assertFalse(driver.findElement(By.cssSelector(".price")).getText().isBlank());
    }

    @Test
    void unknownCarShowsNotFoundPage() {
        driver.get(baseUrl + "/cars/999999");
        assertTrue(driver.getTitle().contains("Not found"), driver.getTitle());
        assertTrue(driver.getPageSource().contains("That car does not exist."));
    }
}