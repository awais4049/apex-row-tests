package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

class AuthTest extends BaseTest {

    private String flashText() {
        return driver.findElement(By.cssSelector(".flash")).getText();
    }

    @Test
    void signupWithShortPasswordShowsError() {
        signUp(uniqueName(), "123");
        assertTrue(flashText().contains("Password must be at least 6 characters."), flashText());
        assertTrue(driver.getCurrentUrl().endsWith("/signup"));
    }

    @Test
    void signupWithInvalidUsernameShowsError() {
        signUp("a!", PASSWORD);
        assertTrue(flashText().contains("Username must be 3 to 20"), flashText());
    }

    @Test
    void signupSuccessLogsTheUserIn() {
        String user = uniqueName();
        signUp(user, PASSWORD);
        assertTrue(flashText().contains("Welcome to Apex Row, " + user), flashText());
        assertTrue(driver.findElement(By.cssSelector("form[action='/logout'] button"))
                .getText().contains("Log out (" + user + ")"));
    }

    @Test
    void duplicateSignupIsRejected() {
        String user = uniqueName();
        signUp(user, PASSWORD);
        driver.manage().deleteAllCookies();
        signUp(user, PASSWORD);
        assertTrue(flashText().contains("already registered"), flashText());
    }

    @Test
    void loginWithWrongPasswordShowsError() {
        logIn("nobody_" + uniqueName(), "wrongpass");
        assertTrue(flashText().contains("Wrong username or password."), flashText());
    }

    @Test
    void loginWithValidCredentialsWorks() {
        String user = uniqueName();
        signUp(user, PASSWORD);
        driver.manage().deleteAllCookies();
        logIn(user, PASSWORD);
        assertTrue(driver.findElement(By.cssSelector("form[action='/logout'] button"))
                .getText().contains("Log out (" + user + ")"));
    }

    @Test
    void logoutReturnsToAnonymousHeader() {
        signUp(uniqueName(), PASSWORD);
        driver.findElement(By.cssSelector("form[action='/logout'] button")).click();
        assertTrue(driver.findElement(By.cssSelector("nav a[href='/login']")).isDisplayed());
        assertTrue(driver.findElements(By.cssSelector("form[action='/logout']")).isEmpty());
    }
}