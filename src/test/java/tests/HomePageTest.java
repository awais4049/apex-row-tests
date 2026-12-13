package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.*;

class HomePageTest extends BaseTest {

    @Test
    void homePageHasTitleAndHeading() {
        driver.get(baseUrl);
        assertTrue(driver.getTitle().contains("Apex Row"));
        assertEquals("Find your next sports car.", driver.findElement(By.tagName("h1")).getText());
    }

    @Test
    void carCountTextMatchesNumberOfCardsFromDatabase() {
        driver.get(baseUrl);
        String text = driver.findElement(By.cssSelector("p[aria-live='polite']")).getText();
        assertTrue(text.matches("Showing \\d+ of \\d+ cars"), text);
        int shown = Integer.parseInt(text.split(" ")[1]);
        assertTrue(shown > 0);
        assertEquals(shown, driver.findElements(By.cssSelector(".card")).size());
    }

    @Test
    void searchWithNoMatchShowsEmptyMessage() {
        driver.get(baseUrl);
        driver.findElement(By.name("q")).sendKeys("zzzzqqqq9999");
        driver.findElement(By.cssSelector("form.filters button")).click();
        assertTrue(driver.findElement(By.cssSelector("p.empty")).getText().contains("No cars match"));
        assertEquals(0, driver.findElements(By.cssSelector(".card")).size());
    }

    @Test
    void searchByBrandReturnsMatchingCar() {
        driver.get(baseUrl);
        String firstCar = driver.findElement(By.cssSelector(".card .nm")).getText();
        String brand = firstCar.split(" ")[0];
        driver.findElement(By.name("q")).sendKeys(brand);
        driver.findElement(By.cssSelector("form.filters button")).click();
        assertTrue(driver.getCurrentUrl().contains("q="));
        assertFalse(driver.findElements(By.cssSelector(".card")).isEmpty());
        assertTrue(driver.findElement(By.cssSelector(".card .nm")).getText().toLowerCase()
                .contains(brand.toLowerCase()));
    }

    @Test
    void fuelFilterIsAppliedToResults() {
        driver.get(baseUrl);
        new Select(driver.findElement(By.name("fuel"))).selectByVisibleText("Hybrid");
        driver.findElement(By.cssSelector("form.filters button")).click();
        assertTrue(driver.getCurrentUrl().contains("fuel=Hybrid"));
        var kinds = driver.findElements(By.cssSelector(".card .info > .kind"));
        if (kinds.isEmpty()) {
            assertTrue(driver.findElement(By.cssSelector("p.empty")).isDisplayed());
        } else {
            kinds.forEach(k -> assertTrue(k.getText().contains("Hybrid"), k.getText()));
        }
    }

    @Test
    void headerLinkOpensLoginPage() {
        driver.get(baseUrl);
        driver.findElement(By.cssSelector("nav a[href='/login']")).click();
        assertTrue(driver.getCurrentUrl().endsWith("/login"));
        assertEquals("Log in", driver.findElement(By.tagName("h2")).getText());
    }

    @Test
    void headerLinkOpensSignupPage() {
        driver.get(baseUrl);
        driver.findElement(By.cssSelector("nav a[href='/signup']")).click();
        assertTrue(driver.getCurrentUrl().endsWith("/signup"));
        assertEquals("Create an account", driver.findElement(By.tagName("h2")).getText());
    }

    @Test
    void healthApiReportsDatabaseUp() {
        driver.get(baseUrl + "/api/health");
        String source = driver.getPageSource();
        assertTrue(source.contains("\"status\":\"ok\""), source);
        assertTrue(source.contains("\"database\":\"up\""), source);
    }
}