package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

class CartTest extends BaseTest {

    @Test
    void cartRequiresLogin() {
        driver.get(baseUrl + "/cart");
        assertTrue(driver.getCurrentUrl().contains("/login"), driver.getCurrentUrl());
    }

    @Test
    void newUserCartIsEmpty() {
        signUp(uniqueName(), PASSWORD);
        driver.get(baseUrl + "/cart");
        assertTrue(driver.findElement(By.cssSelector("p.empty")).getText().contains("Your cart is empty."));
        assertTrue(driver.findElement(By.cssSelector("nav a[href='/cart']")).getText().contains("Cart (0)"));
    }

    @Test
    void addCarToCartThenRemoveIt() {
        signUp(uniqueName(), PASSWORD);
        driver.get(baseUrl);
        driver.findElement(By.cssSelector(".card form[action^='/cart/add/'] button")).click();
        assertTrue(driver.getCurrentUrl().endsWith("/cart"));
        assertTrue(driver.findElement(By.cssSelector(".flash")).getText().contains("Added to your cart."));
        assertEquals(1, driver.findElements(By.cssSelector("table tbody tr")).size());
        assertTrue(driver.findElement(By.cssSelector("nav a[href='/cart']")).getText().contains("Cart (1)"));
        assertTrue(driver.getPageSource().contains("Deposit due today (5%)"));

        driver.findElement(By.cssSelector("form[action^='/cart/remove/'] button")).click();
        assertTrue(driver.findElement(By.cssSelector("p.empty")).getText().contains("Your cart is empty."));
    }
}